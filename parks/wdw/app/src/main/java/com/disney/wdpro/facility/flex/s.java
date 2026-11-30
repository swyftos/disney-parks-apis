package com.disney.wdpro.facility.flex;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.Patterns;
import android.widget.ImageView;
import be.b0;
import be.v;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.r;
import com.bumptech.glide.request.h;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageType;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import com.squareup.picasso.Target;
import h80.e;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ph.j;
import zg.q;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JW\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014JU\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00172\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJG\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00172\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 J?\u0010!\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00172\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b!\u0010\"J/\u0010%\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\u00172\n\b\u0001\u0010\u0018\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b%\u0010&J3\u0010)\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u00152\u0006\u0010(\u001a\u00020\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b)\u0010*JS\u0010-\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0007\u001a\u00020\u00172\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010,\u001a\u00020\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u00102\u0006\u0010/\u001a\u00020\u0015H\u0007¢\u0006\u0004\b0\u00101¨\u00062"}, d2 = {"Lcom/disney/wdpro/support/util/s;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/airbnb/lottie/LottieAnimationView;", "imgvw", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "imageDefinition", "", "defaultPlaceholder", "Landroid/graphics/drawable/Drawable;", "drawablePlaceHolder", "Lcom/disney/wdpro/support/util/q;", "imageCallback", "", "fitCenterCropRight", "", "f", "(Landroid/content/Context;Lcom/airbnb/lottie/LottieAnimationView;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;Lcom/disney/wdpro/support/util/q;Z)V", "", "imageUrl", "Landroid/widget/ImageView;", "placeholder", "Landroid/graphics/Bitmap;", "imageBitmap", "i", "(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;ZLandroid/graphics/Bitmap;)V", "Lcom/squareup/picasso/Target;", "target", "n", "(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;Lcom/squareup/picasso/Target;)V", "l", "(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;Ljava/lang/Integer;Lcom/disney/wdpro/support/util/q;)V", "imgView", "peptasiaDrawable", "p", "(Landroid/widget/ImageView;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;)V", "animationURL", "imageView", "c", "(Landroid/content/Context;Ljava/lang/String;Lcom/airbnb/lottie/LottieAnimationView;Landroid/graphics/drawable/Drawable;)V", "animationUrl", "loops", "e", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/widget/ImageView;Ljava/lang/Integer;ILcom/disney/wdpro/support/util/q;)V", "peptasiaString", "b", "(Ljava/lang/String;)Z", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class s {
    public static final int $stable = 0;

    @NotNull
    public static final s INSTANCE = new s();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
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

    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J;\u0010\u000b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJE\u0010\u0010\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"com/disney/wdpro/support/util/s$b", "Lcom/bumptech/glide/request/h;", "Landroid/graphics/drawable/Drawable;", "Lzg/q;", "e", "", "model", "Lph/j;", "target", "", "isFirstResource", "onLoadFailed", "(Lzg/q;Ljava/lang/Object;Lph/j;Z)Z", "resource", "Lxg/a;", "dataSource", "a", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;Lph/j;Lxg/a;Z)Z", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements h<Drawable> {
        final /* synthetic */ Context $context;
        final /* synthetic */ q $imageCallback;
        final /* synthetic */ String $imageUrl;
        final /* synthetic */ ImageView $imgvw;
        final /* synthetic */ int $loops;
        final /* synthetic */ Integer $placeholder;

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/support/util/s$b$a", "Landroidx/vectordrawable/graphics/drawable/b;", "Landroid/graphics/drawable/Drawable;", "drawable", "", "onAnimationEnd", "(Landroid/graphics/drawable/Drawable;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nImageUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageUtils.kt\ncom/disney/wdpro/support/util/ImageUtils$loadGif$2$onResourceReady$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,214:1\n1#2:215\n*E\n"})
        public static final class a extends androidx.vectordrawable.graphics.drawable.b {
            final /* synthetic */ Context $context;
            final /* synthetic */ String $imageUrl;
            final /* synthetic */ ImageView $imgvw;
            final /* synthetic */ Integer $placeholder;
            final /* synthetic */ Drawable $resource;

            a(String str, ImageView imageView, Drawable drawable, Context context, Integer num) {
                this.$imageUrl = str;
                this.$imgvw = imageView;
                this.$resource = drawable;
                this.$context = context;
                this.$placeholder = num;
            }

            public void onAnimationEnd(Drawable drawable) {
                super.onAnimationEnd(drawable);
                String str = this.$imageUrl;
                if (str != null) {
                    s.m(this.$context, str, this.$imgvw, this.$placeholder, null, 16, null);
                }
                this.$imgvw.setImageDrawable(this.$resource);
            }
        }

        b(q qVar, int i, String str, ImageView imageView, Context context, Integer num) {
            this.$imageCallback = qVar;
            this.$loops = i;
            this.$imageUrl = str;
            this.$imgvw = imageView;
            this.$context = context;
            this.$placeholder = num;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean onResourceReady(Drawable resource, Object model, j<Drawable> target, xg.a dataSource, boolean isFirstResource) {
            if (!(resource instanceof kh.c)) {
                return false;
            }
            kh.c cVar = (kh.c) resource;
            cVar.o(this.$loops);
            cVar.clearAnimationCallbacks();
            cVar.l(new a(this.$imageUrl, this.$imgvw, resource, this.$context, this.$placeholder));
            q qVar = this.$imageCallback;
            if (qVar == null) {
                return false;
            }
            qVar.onSuccess();
            return false;
        }

        public boolean onLoadFailed(q e, Object model, j<Drawable> target, boolean isFirstResource) {
            q qVar = this.$imageCallback;
            if (qVar == null) {
                return false;
            }
            qVar.onError(e);
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00022\u000e\u0010\u0007\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/disney/wdpro/support/util/s$c", "Lcom/squareup/picasso/Callback;", "", "onSuccess", "()V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "onError", "(Ljava/lang/Exception;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Callback {
        final /* synthetic */ q $imageCallback;
        final /* synthetic */ String $imageUrl;
        final /* synthetic */ ImageView $imgvw;

        c(String str, ImageView imageView, q qVar) {
            this.$imageUrl = str;
            this.$imgvw = imageView;
            this.$imageCallback = qVar;
        }

        public void onError(Exception e) {
            q qVar = this.$imageCallback;
            if (qVar != null) {
                qVar.onError(e);
            }
        }

        public void onSuccess() {
            Picasso.get().load(this.$imageUrl).into(this.$imgvw);
            q qVar = this.$imageCallback;
            if (qVar != null) {
                qVar.onSuccess();
            }
        }
    }

    private s() {
    }

    @JvmStatic
    public static final boolean b(@NotNull String peptasiaString) {
        Intrinsics.checkNotNullParameter(peptasiaString, "peptasiaString");
        try {
            Long.parseLong(peptasiaString, CharsKt.checkRadix(16));
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    private final void c(Context context, String animationURL, final LottieAnimationView imageView, Drawable drawablePlaceHolder) {
        r rVarP;
        imageView.setImageDrawable(drawablePlaceHolder);
        if (Patterns.WEB_URL.matcher(animationURL).matches()) {
            rVarP = v.J(context, animationURL);
            Intrinsics.checkNotNull(rVarP);
        } else {
            rVarP = v.p(context, animationURL);
            Intrinsics.checkNotNull(rVarP);
        }
        rVarP.d(new b0() { // from class: com.disney.wdpro.support.util.r
            public final void onResult(Object obj) {
                s.d(imageView, (be.j) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(LottieAnimationView lottieAnimationView, be.j jVar) {
        lottieAnimationView.setComposition(jVar);
    }

    private final void e(Context context, String animationUrl, String imageUrl, ImageView imgvw, Integer placeholder, int loops, q imageCallback) {
        com.bumptech.glide.j jVarL = com.bumptech.glide.b.t(context).l(animationUrl);
        Intrinsics.checkNotNullExpressionValue(jVarL, "load(...)");
        if (placeholder != null) {
            jVarL.Y(placeholder.intValue());
        }
        jVarL.B0(new b(imageCallback, loops, imageUrl, imgvw, context, placeholder)).z0(imgvw);
    }

    @JvmStatic
    public static final void f(@NotNull Context context, @NotNull LottieAnimationView imgvw, @Nullable ImageDefinition imageDefinition, @Nullable Integer defaultPlaceholder, @Nullable Drawable drawablePlaceHolder, @Nullable q imageCallback, boolean fitCenterCropRight) {
        Integer placeHolderDrawable;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imgvw, "imgvw");
        Integer num = (imageDefinition == null || (placeHolderDrawable = imageDefinition.getPlaceHolderDrawable()) == null) ? defaultPlaceholder : placeHolderDrawable;
        if ((imageDefinition != null ? imageDefinition.getImageRef() : null) == null) {
            if ((imageDefinition != null ? imageDefinition.imageBitmapData() : null) != null) {
                i(context, "", imgvw, num, drawablePlaceHolder, fitCenterCropRight, imageDefinition.getImageBitmap());
                return;
            } else {
                INSTANCE.p(imgvw, num, drawablePlaceHolder);
                return;
            }
        }
        int i = a.$EnumSwitchMapping$0[imageDefinition.getImageType().ordinal()];
        if (i == 1) {
            INSTANCE.c(context, imageDefinition.getImageRef(), imgvw, drawablePlaceHolder);
        } else if (i == 2) {
            INSTANCE.e(context, imageDefinition.getImageRef(), imageDefinition.getImageFallback(), imgvw, num, imageDefinition.getLoops(), imageCallback);
        } else {
            if (i != 3) {
                return;
            }
            k(context, imageDefinition.getImageRef(), imgvw, num, drawablePlaceHolder, fitCenterCropRight, null, 64, null);
        }
    }

    @JvmStatic
    @JvmOverloads
    public static final void g(@NotNull Context context, @NotNull String str, @NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "imageUrl");
        Intrinsics.checkNotNullParameter(imageView, "imgvw");
        k(context, str, imageView, null, null, false, null, 120, null);
    }

    @JvmStatic
    @JvmOverloads
    public static final void h(@NotNull Context context, @NotNull String str, @NotNull ImageView imageView, @Nullable Integer num, @Nullable Drawable drawable, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "imageUrl");
        Intrinsics.checkNotNullParameter(imageView, "imgvw");
        k(context, str, imageView, num, drawable, z, null, 64, null);
    }

    @JvmStatic
    @JvmOverloads
    public static final void i(@NotNull Context context, @NotNull String imageUrl, @NotNull ImageView imgvw, @Nullable Integer placeholder, @Nullable Drawable drawablePlaceHolder, boolean fitCenterCropRight, @Nullable Bitmap imageBitmap) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(imgvw, "imgvw");
        if (StringsKt.isBlank(imageUrl)) {
            if (imageBitmap != null) {
                imgvw.setImageBitmap(imageBitmap);
                return;
            } else {
                INSTANCE.p(imgvw, placeholder, drawablePlaceHolder);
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

    public static /* synthetic */ void j(Context context, LottieAnimationView lottieAnimationView, ImageDefinition imageDefinition, Integer num, Drawable drawable, q qVar, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 16) != 0) {
            drawable = null;
        }
        if ((i & 32) != 0) {
            qVar = null;
        }
        if ((i & 64) != 0) {
            z = false;
        }
        f(context, lottieAnimationView, imageDefinition, num, drawable, qVar, z);
    }

    public static /* synthetic */ void k(Context context, String str, ImageView imageView, Integer num, Drawable drawable, boolean z, Bitmap bitmap, int i, Object obj) {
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
        i(context, str, imageView, num, drawable, z, bitmap);
    }

    @JvmStatic
    public static final void l(@NotNull Context context, @NotNull String imageUrl, @NotNull ImageView imgvw, @Nullable Integer placeholder, @Nullable q imageCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(imgvw, "imgvw");
        if (StringsKt.isBlank(imageUrl)) {
            q(INSTANCE, imgvw, placeholder, null, 4, null);
        } else {
            Picasso.get().load(imageUrl).fetch(new c(imageUrl, imgvw, imageCallback));
        }
    }

    public static /* synthetic */ void m(Context context, String str, ImageView imageView, Integer num, q qVar, int i, Object obj) {
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 16) != 0) {
            qVar = null;
        }
        l(context, str, imageView, num, qVar);
    }

    @JvmStatic
    public static final void n(@NotNull Context context, @NotNull String imageUrl, @NotNull ImageView imgvw, @Nullable Integer placeholder, @Nullable Drawable drawablePlaceHolder, @NotNull Target target) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(imgvw, "imgvw");
        Intrinsics.checkNotNullParameter(target, "target");
        if (StringsKt.isBlank(imageUrl)) {
            INSTANCE.p(imgvw, placeholder, drawablePlaceHolder);
            return;
        }
        RequestCreator requestCreatorLoad = Picasso.get().load(imageUrl);
        if (drawablePlaceHolder != null) {
            requestCreatorLoad.placeholder(drawablePlaceHolder);
        } else if (placeholder != null) {
            requestCreatorLoad.placeholder(placeholder.intValue());
        }
        requestCreatorLoad.into(target);
    }

    public static /* synthetic */ void o(Context context, String str, ImageView imageView, Integer num, Drawable drawable, Target target, int i, Object obj) {
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 16) != 0) {
            drawable = null;
        }
        n(context, str, imageView, num, drawable, target);
    }

    private final void p(ImageView imgView, Integer placeholder, Drawable peptasiaDrawable) {
        RequestCreator requestCreatorLoad = Picasso.get().load((String) null);
        if (peptasiaDrawable != null) {
            requestCreatorLoad.placeholder(peptasiaDrawable);
        } else {
            requestCreatorLoad.placeholder(placeholder != null ? placeholder.intValue() : e.card_placeholder);
        }
        requestCreatorLoad.into(imgView);
    }

    static /* synthetic */ void q(s sVar, ImageView imageView, Integer num, Drawable drawable, int i, Object obj) {
        if ((i & 4) != 0) {
            drawable = null;
        }
        sVar.p(imageView, num, drawable);
    }
}
