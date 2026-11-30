package com.disney.wdpro.support.dashboard;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.Patterns;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieDrawable;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.util.ImageUtils;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.disney.wdpro.support.views.HyperionButton;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CardAdapter.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\f\b\u0000\u0010\u0001*\u0006\u0012\u0002\b\u00030\u00022\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0015\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0010J\b\u0010\u0011\u001a\u00020\u000eH\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0004J8\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\bJ+\u0010\u001d\u001a\u00020\b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001c\u001a\u00020\b¢\u0006\u0002\u0010 J\u0018\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u0013H\u0002JE\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020&2\u0006\u0010\"\u001a\u00020\u00172\b\u0010'\u001a\u0004\u0018\u00010\u00172\u0006\u0010#\u001a\u00020(2\n\b\u0003\u0010)\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010*\u001a\u00020\bH\u0002¢\u0006\u0002\u0010+J=\u0010,\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00172\u0006\u0010#\u001a\u00020(2\n\b\u0003\u0010)\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0002\u0010.J\u0014\u0010/\u001a\u00020\u000e2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\b\u00100\u001a\u00020\u000eH\u0016J\u001e\u00101\u001a\u00020\u000e2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u00022\b\u00102\u001a\u0004\u0018\u00010\u0013H\u0004J \u00103\u001a\u00020\u000e2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000209H\u0004J\u001e\u0010:\u001a\u00020\u000e2\u0006\u0010;\u001a\u00020\u00052\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000209J\u001e\u0010:\u001a\u00020\u000e2\u0006\u0010;\u001a\u00020<2\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000209J\u0014\u0010=\u001a\u00020\u000e*\u00020<2\b\u0010>\u001a\u0004\u0018\u00010?R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006@"}, d2 = {"Lcom/disney/wdpro/support/dashboard/ViewHolder;", "T", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "itemIndex", "", "getItemIndex", "()I", "setItemIndex", "(I)V", "bind", "", "cardViewItem", "(Lcom/disney/wdpro/support/dashboard/CardViewItem;)V", "clearLottieAnimationOnViewRecycled", "animationView", "Lcom/airbnb/lottie/LottieAnimationView;", "computeBackground", "Landroid/graphics/drawable/Drawable;", "gradientStartColor", "", "gradientEndColor", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "gradientOrientation", "Landroid/graphics/drawable/GradientDrawable$Orientation;", "defaultColor", "computeEffectiveColor", "resColor", "hexColor", "(Ljava/lang/Integer;Ljava/lang/String;I)I", "loadAnimation", "animationUrl", "imgvw", "loadGif", "context", "Landroid/content/Context;", "imageUrl", "Landroid/widget/ImageView;", "placeholder", "loops", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/widget/ImageView;Ljava/lang/Integer;I)V", "loadImage", "drawablePlaceHolder", "(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;)V", "onViewAttached", "onViewDetached", "playAnimation", "imageView", "setHyperionButtonProperties", "ctaVw", "Lcom/disney/wdpro/support/views/HyperionButton;", "cta", "Lcom/disney/wdpro/support/dashboard/CTA;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "setupAction", "vw", "Landroid/widget/TextView;", "setText", "text", "Lcom/disney/wdpro/support/dashboard/Text;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class ViewHolder<T extends CardViewItem<?>> extends RecyclerView.ViewHolder {
    private int itemIndex;

    public abstract void bind(T cardViewItem);

    public void clearLottieAnimationOnViewRecycled() {
    }

    public void onViewAttached(CardViewItem<?> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
    }

    public void onViewDetached() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        this.itemIndex = -1;
    }

    public final int getItemIndex() {
        return this.itemIndex;
    }

    public final void setItemIndex(int i) {
        this.itemIndex = i;
    }

    public final void setupAction(TextView vw, CTA cta, ActionHandler actionHandler) {
        Intrinsics.checkNotNullParameter(vw, "vw");
        Intrinsics.checkNotNullParameter(cta, "cta");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        vw.setText(cta.getText().getText());
        vw.setVisibility(0);
        setupAction(vw, cta, actionHandler);
    }

    public final void setupAction(View vw, final CTA cta, final ActionHandler actionHandler) {
        Intrinsics.checkNotNullParameter(vw, "vw");
        Intrinsics.checkNotNullParameter(cta, "cta");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        vw.setOnClickListener(new DebouncedOnClickListener() { // from class: com.disney.wdpro.support.dashboard.ViewHolder.setupAction.1
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View v) {
                actionHandler.handleAction(cta.getAction(), cta.getAnalytics());
            }
        });
    }

    public final void setText(TextView textView, Text text) {
        Unit unit;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (text != null) {
            textView.setText(text.getText());
            textView.setVisibility(0);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            textView.setVisibility(8);
        }
    }

    public static /* synthetic */ void loadImage$default(ViewHolder viewHolder, Context context, String str, ImageView imageView, Integer num, Drawable drawable, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadImage");
        }
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 16) != 0) {
            drawable = null;
        }
        viewHolder.loadImage(context, str, imageView, num, drawable);
    }

    public void loadImage(Context context, String imageUrl, ImageView imgvw, Integer placeholder, Drawable drawablePlaceHolder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(imgvw, "imgvw");
        ImageUtils.loadImage$default(context, imageUrl, imgvw, placeholder, drawablePlaceHolder, false, (Bitmap) null, 96, (Object) null);
    }

    protected final void clearLottieAnimationOnViewRecycled(LottieAnimationView animationView) {
        Intrinsics.checkNotNullParameter(animationView, "animationView");
        animationView.cancelAnimation();
        LottieDrawable drawable = animationView.getDrawable();
        if (drawable == null || !(drawable instanceof LottieDrawable)) {
            return;
        }
        drawable.clearComposition();
    }

    public static /* synthetic */ int computeEffectiveColor$default(ViewHolder viewHolder, Integer num, String str, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: computeEffectiveColor");
        }
        if ((i2 & 1) != 0) {
            num = null;
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        return viewHolder.computeEffectiveColor(num, str, i);
    }

    public final int computeEffectiveColor(Integer resColor, String hexColor, int defaultColor) {
        if (resColor != null) {
            return ContextCompat.getColor(((RecyclerView.ViewHolder) this).itemView.getContext(), resColor.intValue());
        }
        Integer numValueOf = null;
        if (hexColor != null) {
            if (StringsKt.contains$default(hexColor, "#", false, 2, (Object) null)) {
                try {
                    numValueOf = Integer.valueOf(Color.parseColor(String.valueOf(hexColor)));
                } catch (Exception unused) {
                }
            } else {
                try {
                    numValueOf = Integer.valueOf(Color.parseColor("#" + hexColor));
                } catch (Exception unused2) {
                }
            }
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return ContextCompat.getColor(((RecyclerView.ViewHolder) this).itemView.getContext(), defaultColor);
    }

    public static /* synthetic */ Drawable computeBackground$default(ViewHolder viewHolder, String str, String str2, String str3, GradientDrawable.Orientation orientation, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: computeBackground");
        }
        if ((i2 & 8) != 0) {
            orientation = GradientDrawable.Orientation.TL_BR;
        }
        GradientDrawable.Orientation orientation2 = orientation;
        if ((i2 & 16) != 0) {
            i = R.color.white;
        }
        return viewHolder.computeBackground(str, str2, str3, orientation2, i);
    }

    public final Drawable computeBackground(String gradientStartColor, String gradientEndColor, String backgroundColor, GradientDrawable.Orientation gradientOrientation, int defaultColor) {
        Intrinsics.checkNotNullParameter(gradientOrientation, "gradientOrientation");
        if (gradientStartColor != null && gradientEndColor != null) {
            int iComputeEffectiveColor$default = computeEffectiveColor$default(this, null, gradientStartColor, defaultColor, 1, null);
            int iComputeEffectiveColor$default2 = computeEffectiveColor$default(this, null, gradientEndColor, defaultColor, 1, null);
            if (iComputeEffectiveColor$default != iComputeEffectiveColor$default2) {
                return new GradientDrawable(gradientOrientation, new int[]{iComputeEffectiveColor$default, iComputeEffectiveColor$default2});
            }
            return new ColorDrawable(iComputeEffectiveColor$default);
        }
        return new ColorDrawable(computeEffectiveColor$default(this, null, backgroundColor, defaultColor, 1, null));
    }

    private final void loadAnimation(String animationUrl, LottieAnimationView imgvw) {
        String str = animationUrl;
        ((View) imgvw).setVisibility(str == null || str.length() == 0 ? 8 : 0);
        if (Patterns.WEB_URL.matcher(str).matches()) {
            imgvw.setAnimationFromUrl(animationUrl);
        } else {
            imgvw.setAnimation(animationUrl);
        }
    }

    static /* synthetic */ void loadGif$default(ViewHolder viewHolder, Context context, String str, String str2, ImageView imageView, Integer num, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadGif");
        }
        if ((i2 & 16) != 0) {
            num = null;
        }
        Integer num2 = num;
        if ((i2 & 32) != 0) {
            i = 0;
        }
        viewHolder.loadGif(context, str, str2, imageView, num2, i);
    }

    private final void loadGif(final Context context, String animationUrl, final String imageUrl, final ImageView imgvw, final Integer placeholder, final int loops) {
        RequestBuilder requestBuilderLoad = Glide.with(context).load(animationUrl);
        Intrinsics.checkNotNullExpressionValue(requestBuilderLoad, "with(context).load(animationUrl)");
        if (placeholder != null) {
            requestBuilderLoad.placeholder(placeholder.intValue());
        }
        requestBuilderLoad.listener(new RequestListener<Drawable>() { // from class: com.disney.wdpro.support.dashboard.ViewHolder.loadGif.2
            public boolean onLoadFailed(GlideException e, Object model, Target<Drawable> target, boolean isFirstResource) {
                return false;
            }

            public /* bridge */ /* synthetic */ boolean onResourceReady(Object obj, Object obj2, Target target, DataSource dataSource, boolean z) {
                return onResourceReady((Drawable) obj, obj2, (Target<Drawable>) target, dataSource, z);
            }

            public boolean onResourceReady(Drawable resource, Object model, Target<Drawable> target, DataSource dataSource, boolean isFirstResource) {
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
                gifDrawable.registerAnimationCallback(new Animatable2Compat.AnimationCallback() { // from class: com.disney.wdpro.support.dashboard.ViewHolder$loadGif$2$onResourceReady$1
                    public void onAnimationEnd(Drawable drawable) {
                        super.onAnimationEnd(drawable);
                        String str2 = str;
                        if (str2 != null) {
                            ImageUtils.loadImageAsync$default(context2, str2, imageView, num, null, 16, null);
                        }
                    }
                });
                return false;
            }
        }).into(imgvw);
    }

    protected final void playAnimation(CardViewItem<?> cardViewItem, LottieAnimationView imageView) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        if (cardViewItem.getAnimationPlayed()) {
            if (imageView == null) {
                return;
            }
            imageView.setProgress(1.0f);
        } else {
            if (imageView != null) {
                imageView.playAnimation();
            }
            cardViewItem.setAnimationPlayed(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final void setHyperionButtonProperties(HyperionButton ctaVw, CTA cta, ActionHandler actionHandler) {
        Intrinsics.checkNotNullParameter(ctaVw, "ctaVw");
        Intrinsics.checkNotNullParameter(cta, "cta");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        ctaVw.setButtonProperties(cta);
        setupAction((View) ctaVw, cta, actionHandler);
    }
}
