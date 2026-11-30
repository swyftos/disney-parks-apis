package com.disney.wdpro.support.dashboard;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.Patterns;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.views.HyperionButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b'\u0018\u0000*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJG\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\u00122\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00028\u0000H&¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010!\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J%\u0010!\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010#J\u001b\u0010&\u001a\u00020\f*\u00020\u001b2\b\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b&\u0010'J?\u0010*\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00122\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J\u001b\u0010,\u001a\u00020\f2\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0016¢\u0006\u0004\b,\u0010\u001aJ\u000f\u0010-\u001a\u00020\fH\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\fH\u0016¢\u0006\u0004\b/\u0010.J\u0017\u0010/\u001a\u00020\f2\u0006\u00100\u001a\u00020\nH\u0004¢\u0006\u0004\b/\u00101J-\u00105\u001a\u00020\u00132\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u00103\u001a\u0004\u0018\u00010\b2\u0006\u00104\u001a\u00020\u0013¢\u0006\u0004\b5\u00106J?\u0010<\u001a\u00020(2\b\u00107\u001a\u0004\u0018\u00010\b2\b\u00108\u001a\u0004\u0018\u00010\b2\b\u00109\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010;\u001a\u00020:2\b\b\u0002\u00104\u001a\u00020\u0013¢\u0006\u0004\b<\u0010=J%\u0010?\u001a\u00020\f2\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u00012\b\u0010>\u001a\u0004\u0018\u00010\nH\u0004¢\u0006\u0004\b?\u0010@J'\u0010C\u001a\u00020\f2\u0006\u0010B\u001a\u00020A2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0004¢\u0006\u0004\bC\u0010DR\"\u0010E\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010J¨\u0006K"}, d2 = {"Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "T", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "", "animationUrl", "Lcom/airbnb/lottie/LottieAnimationView;", "imgvw", "", "loadAnimation", "(Ljava/lang/String;Lcom/airbnb/lottie/LottieAnimationView;)V", "Landroid/content/Context;", "context", "imageUrl", "Landroid/widget/ImageView;", "", "placeholder", "loops", "loadGif", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/widget/ImageView;Ljava/lang/Integer;I)V", "cardViewItem", "bind", "(Lcom/disney/wdpro/support/dashboard/CardViewItem;)V", "Landroid/widget/TextView;", "vw", "Lcom/disney/wdpro/support/dashboard/CTA;", "cta", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "actionHandler", "setupAction", "(Landroid/widget/TextView;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "Lcom/disney/wdpro/support/dashboard/Text;", "text", "setText", "(Landroid/widget/TextView;Lcom/disney/wdpro/support/dashboard/Text;)V", "Landroid/graphics/drawable/Drawable;", "drawablePlaceHolder", "loadImage", "(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;)V", "onViewAttached", "onViewDetached", "()V", "clearLottieAnimationOnViewRecycled", "animationView", "(Lcom/airbnb/lottie/LottieAnimationView;)V", "resColor", "hexColor", "defaultColor", "computeEffectiveColor", "(Ljava/lang/Integer;Ljava/lang/String;I)I", "gradientStartColor", "gradientEndColor", "backgroundColor", "Landroid/graphics/drawable/GradientDrawable$Orientation;", "gradientOrientation", "computeBackground", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/GradientDrawable$Orientation;I)Landroid/graphics/drawable/Drawable;", "imageView", "playAnimation", "(Lcom/disney/wdpro/support/dashboard/CardViewItem;Lcom/airbnb/lottie/LottieAnimationView;)V", "Lcom/disney/wdpro/support/views/HyperionButton;", "ctaVw", "setHyperionButtonProperties", "(Lcom/disney/wdpro/support/views/HyperionButton;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "itemIndex", "I", "getItemIndex", "()I", "setItemIndex", "(I)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardAdapter.kt\ncom/disney/wdpro/support/dashboard/ViewHolder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2120:1\n257#2,2:2121\n299#2,2:2124\n1#3:2123\n*S KotlinDebug\n*F\n+ 1 CardAdapter.kt\ncom/disney/wdpro/support/dashboard/ViewHolder\n*L\n305#1:2121,2\n397#1:2124,2\n*E\n"})
public abstract class ViewHolder<T extends CardViewItem<?>> extends RecyclerView.f0 {
    public static final int $stable = 8;
    private int itemIndex;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        this.itemIndex = -1;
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
            i = j70.c.white;
        }
        return viewHolder.computeBackground(str, str2, str3, orientation2, i);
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

    private final void loadAnimation(String animationUrl, LottieAnimationView imgvw) {
        imgvw.setVisibility(animationUrl == null || animationUrl.length() == 0 ? 8 : 0);
        if (Patterns.WEB_URL.matcher(animationUrl).matches()) {
            imgvw.setAnimationFromUrl(animationUrl);
        } else {
            imgvw.setAnimation(animationUrl);
        }
    }

    private final void loadGif(final Context context, String animationUrl, final String imageUrl, final ImageView imgvw, final Integer placeholder, final int loops) {
        com.bumptech.glide.n nVarN = com.bumptech.glide.b.t(context).n(animationUrl);
        Intrinsics.checkNotNullExpressionValue(nVarN, "load(...)");
        if (placeholder != null) {
            nVarN.e0(placeholder.intValue());
        }
        nVarN.Q0(new com.bumptech.glide.request.f<Drawable>() { // from class: com.disney.wdpro.support.dashboard.ViewHolder.loadGif.2
            public boolean onLoadFailed(wg.q e, Object model, mh.i<Drawable> target, boolean isFirstResource) {
                return false;
            }

            public /* bridge */ /* synthetic */ boolean onResourceReady(Object obj, Object obj2, mh.i iVar, ug.a aVar, boolean z) {
                return onResourceReady((Drawable) obj, obj2, (mh.i<Drawable>) iVar, aVar, z);
            }

            public boolean onResourceReady(Drawable resource, Object model, mh.i<Drawable> target, ug.a dataSource, boolean isFirstResource) {
                if (!(resource instanceof hh.c)) {
                    return false;
                }
                hh.c cVar = (hh.c) resource;
                cVar.o(loops);
                cVar.clearAnimationCallbacks();
                final String str = imageUrl;
                final Context context2 = context;
                final ImageView imageView = imgvw;
                final Integer num = placeholder;
                cVar.l(new androidx.vectordrawable.graphics.drawable.b() { // from class: com.disney.wdpro.support.dashboard.ViewHolder$loadGif$2$onResourceReady$1
                    public void onAnimationEnd(Drawable drawable) {
                        super.onAnimationEnd(drawable);
                        String str2 = str;
                        if (str2 != null) {
                            v80.p.l(context2, str2, imageView, num, null, 16, null);
                        }
                    }
                });
                return false;
            }
        }).O0(imgvw);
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

    public abstract void bind(T cardViewItem);

    public void clearLottieAnimationOnViewRecycled() {
    }

    public final Drawable computeBackground(String gradientStartColor, String gradientEndColor, String backgroundColor, GradientDrawable.Orientation gradientOrientation, int defaultColor) {
        Intrinsics.checkNotNullParameter(gradientOrientation, "gradientOrientation");
        if (gradientStartColor == null || gradientEndColor == null) {
            return new ColorDrawable(computeEffectiveColor$default(this, null, backgroundColor, defaultColor, 1, null));
        }
        int iComputeEffectiveColor$default = computeEffectiveColor$default(this, null, gradientStartColor, defaultColor, 1, null);
        int iComputeEffectiveColor$default2 = computeEffectiveColor$default(this, null, gradientEndColor, defaultColor, 1, null);
        return iComputeEffectiveColor$default != iComputeEffectiveColor$default2 ? new GradientDrawable(gradientOrientation, new int[]{iComputeEffectiveColor$default, iComputeEffectiveColor$default2}) : new ColorDrawable(iComputeEffectiveColor$default);
    }

    public final int computeEffectiveColor(Integer resColor, String hexColor, int defaultColor) {
        if (resColor != null) {
            return androidx.core.content.a.getColor(((RecyclerView.f0) this).itemView.getContext(), resColor.intValue());
        }
        Integer numValueOf = null;
        if (hexColor != null) {
            try {
                if (StringsKt.contains$default(hexColor, "#", false, 2, (Object) null)) {
                    numValueOf = Integer.valueOf(Color.parseColor(hexColor));
                } else {
                    numValueOf = Integer.valueOf(Color.parseColor("#" + hexColor));
                }
            } catch (Exception unused) {
            }
        }
        return numValueOf != null ? numValueOf.intValue() : androidx.core.content.a.getColor(((RecyclerView.f0) this).itemView.getContext(), defaultColor);
    }

    public final int getItemIndex() {
        return this.itemIndex;
    }

    public void loadImage(Context context, String imageUrl, ImageView imgvw, Integer placeholder, Drawable drawablePlaceHolder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(imgvw, "imgvw");
        v80.p.j(context, imageUrl, imgvw, placeholder, drawablePlaceHolder, false, null, 96, null);
    }

    public void onViewAttached(CardViewItem<?> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
    }

    public void onViewDetached() {
    }

    protected final void playAnimation(CardViewItem<?> cardViewItem, LottieAnimationView imageView) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        if (cardViewItem.getAnimationPlayed()) {
            if (imageView != null) {
                imageView.setProgress(1.0f);
            }
        } else {
            if (imageView != null) {
                imageView.t();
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

    public final void setItemIndex(int i) {
        this.itemIndex = i;
    }

    public final void setText(TextView textView, Text text) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (text == null) {
            textView.setVisibility(8);
        } else {
            textView.setText(text.getText());
            textView.setVisibility(0);
        }
    }

    public final void setupAction(TextView vw, CTA cta, ActionHandler actionHandler) {
        Intrinsics.checkNotNullParameter(vw, "vw");
        Intrinsics.checkNotNullParameter(cta, "cta");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        vw.setText(cta.getText().getText());
        vw.setVisibility(0);
        setupAction(vw, cta, actionHandler);
    }

    protected final void clearLottieAnimationOnViewRecycled(LottieAnimationView animationView) {
        Intrinsics.checkNotNullParameter(animationView, "animationView");
        animationView.k();
        com.airbnb.lottie.p drawable = animationView.getDrawable();
        if (drawable == null || !(drawable instanceof com.airbnb.lottie.p)) {
            return;
        }
        drawable.w();
    }

    public final void setupAction(View vw, final CTA cta, final ActionHandler actionHandler) {
        Intrinsics.checkNotNullParameter(vw, "vw");
        Intrinsics.checkNotNullParameter(cta, "cta");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        vw.setOnClickListener(new com.disney.wdpro.support.views.n() { // from class: com.disney.wdpro.support.dashboard.ViewHolder.setupAction.1
            @Override // com.disney.wdpro.support.views.n
            public void onDebouncedClick(View v) {
                actionHandler.handleAction(cta.getAction(), cta.getAnalytics());
            }
        });
    }
}
