package com.disney.wdpro.virtualqueue.ui.common;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.squareup.picasso.c0;
import com.squareup.picasso.j0;
import com.squareup.picasso.v;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ud.b0;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001!B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JA\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012JQ\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00192\b\b\u0002\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 ¨\u0006\""}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "url", "Landroid/widget/ImageView;", "imageView", "Lcom/squareup/picasso/j0;", "transformation", "Landroid/view/View;", "placeHolder", "Lcom/squareup/picasso/e;", "callback", "", "loadImage", "(Ljava/lang/String;Landroid/widget/ImageView;Lcom/squareup/picasso/j0;Landroid/view/View;Lcom/squareup/picasso/e;)V", "Lcom/airbnb/lottie/LottieAnimationView;", "lottieView", "Landroid/widget/TextView;", "placeholder", "Landroid/animation/Animator$AnimatorListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lud/b0;", "", "failureListener", "", "pauseOnLoad", "loadLottieAnimation", "(Ljava/lang/String;Lcom/airbnb/lottie/LottieAnimationView;Landroid/widget/TextView;Landroid/animation/Animator$AnimatorListener;Lud/b0;Z)V", "Landroid/content/Context;", "CircleTransform", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PicassoUtils {
    public static final int $stable = 8;
    private final Context context;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils$CircleTransform;", "Lcom/squareup/picasso/j0;", "<init>", "()V", "Landroid/graphics/Bitmap;", "source", "transform", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "", "key", "()Ljava/lang/String;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CircleTransform implements j0 {
        public static final int $stable = 0;

        public String key() {
            return "circle";
        }

        public Bitmap transform(Bitmap source) {
            Intrinsics.checkNotNullParameter(source, "source");
            int iMin = Math.min(source.getWidth(), source.getHeight());
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(source, (source.getWidth() - iMin) / 2, (source.getHeight() - iMin) / 2, iMin, iMin);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            if (!Intrinsics.areEqual(bitmapCreateBitmap, source)) {
                source.recycle();
            }
            Bitmap.Config config = source.getConfig();
            if (config == null) {
                config = Bitmap.Config.ALPHA_8;
            }
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(iMin, iMin, config);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap2, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCreateBitmap2);
            Paint paint = new Paint();
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint.setShader(new BitmapShader(bitmapCreateBitmap, tileMode, tileMode));
            paint.setAntiAlias(true);
            float f = iMin / 2.0f;
            canvas.drawCircle(f, f, f, paint);
            bitmapCreateBitmap.recycle();
            return bitmapCreateBitmap2;
        }
    }

    @Inject
    public PicassoUtils(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public static /* synthetic */ void loadImage$default(PicassoUtils picassoUtils, String str, ImageView imageView, j0 j0Var, View view, com.squareup.picasso.e eVar, int i, Object obj) {
        if ((i & 4) != 0) {
            j0Var = null;
        }
        if ((i & 8) != 0) {
            view = null;
        }
        if ((i & 16) != 0) {
            eVar = null;
        }
        picassoUtils.loadImage(str, imageView, j0Var, view, eVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void loadLottieAnimation$default(PicassoUtils picassoUtils, String str, LottieAnimationView lottieAnimationView, TextView textView, Animator.AnimatorListener animatorListener, b0 b0Var, boolean z, int i, Object obj) {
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
        picassoUtils.loadLottieAnimation(str, lottieAnimationView, textView, animatorListener, b0Var, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadLottieAnimation$lambda$0(LottieAnimationView lottieAnimationView, Animator.AnimatorListener animatorListener, TextView textView, boolean z, ud.j jVar) {
        lottieAnimationView.setComposition(jVar);
        if (animatorListener != null) {
            lottieAnimationView.u();
            lottieAnimationView.i(animatorListener);
        }
        if (textView != null) {
            textView.setVisibility(8);
        }
        lottieAnimationView.setVisibility(0);
        lottieAnimationView.t();
        if (z) {
            lottieAnimationView.setFrame(0);
            lottieAnimationView.s();
        }
    }

    public final void loadImage(String url, final ImageView imageView, j0 transformation, final View placeHolder, final com.squareup.picasso.e callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        imageView.setVisibility(8);
        if (url.length() == 0) {
            return;
        }
        c0 c0VarR = v.h().l(url).r(url);
        if (transformation != null) {
            c0VarR = c0VarR.s(transformation);
        }
        if (placeHolder != null) {
            c0VarR = c0VarR.m();
            placeHolder.setVisibility(0);
        }
        c0VarR.j(imageView, new com.squareup.picasso.e() { // from class: com.disney.wdpro.virtualqueue.ui.common.PicassoUtils.loadImage.2
            public void onError(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                View view = placeHolder;
                if (view != null) {
                    view.setVisibility(0);
                }
                imageView.setVisibility(8);
                com.squareup.picasso.e eVar = callback;
                if (eVar != null) {
                    eVar.onError(e);
                }
            }

            public void onSuccess() {
                View view = placeHolder;
                if (view != null) {
                    view.setVisibility(8);
                }
                imageView.setVisibility(0);
                com.squareup.picasso.e eVar = callback;
                if (eVar != null) {
                    eVar.onSuccess();
                }
            }
        });
    }

    public final void loadLottieAnimation(String url, final LottieAnimationView lottieView, final TextView placeholder, final Animator.AnimatorListener listener, b0<Throwable> failureListener, final boolean pauseOnLoad) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(lottieView, "lottieView");
        com.airbnb.lottie.r rVarJ = ud.v.J(this.context, url);
        if (placeholder != null) {
            placeholder.setVisibility(0);
        }
        rVarJ.d(new b0() { // from class: com.disney.wdpro.virtualqueue.ui.common.l
            public final void onResult(Object obj) {
                PicassoUtils.loadLottieAnimation$lambda$0(lottieView, listener, placeholder, pauseOnLoad, (ud.j) obj);
            }
        });
        if (failureListener != null) {
            rVarJ.c(failureListener);
        }
    }
}
