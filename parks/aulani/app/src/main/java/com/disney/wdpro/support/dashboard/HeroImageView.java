package com.disney.wdpro.support.dashboard;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.ViewUtil;
import com.disney.wdpro.support.views.AnimatedImageView;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: HeroImageView.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u001aJ\b\u0010\u001b\u001a\u00020\tH\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0002J\u001c\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\b\u0002\u0010!\u001a\u00020\tH\u0007R&\u0010\f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t8\u0006@FX\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R&\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t8\u0006@FX\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R&\u0010\u0014\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t8\u0006@FX\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010¨\u0006\""}, d2 = {"Lcom/disney/wdpro/support/dashboard/HeroImageView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", AppMeasurementSdk.ConditionalUserProperty.VALUE, "defaultBackgroundColorResId", "getDefaultBackgroundColorResId", "()I", "setDefaultBackgroundColorResId", "(I)V", "defaultPlaceHolderIconResId", "getDefaultPlaceHolderIconResId", "setDefaultPlaceHolderIconResId", "defaultTextColorResId", "getDefaultTextColorResId", "setDefaultTextColorResId", "lottieAnimationView", "Lcom/airbnb/lottie/LottieAnimationView;", "placeholderTextView", "Landroid/widget/TextView;", "setDefaultHeight", "setDefaults", "", "setImage", "animatedImageCardItem", "Lcom/disney/wdpro/support/dashboard/AnimatedImageCardItem;", "repeatingCount", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HeroImageView extends ConstraintLayout {
    public Map<Integer, View> _$_findViewCache;
    private int defaultBackgroundColorResId;
    private int defaultPlaceHolderIconResId;
    private int defaultTextColorResId;

    /* JADX INFO: compiled from: HeroImageView.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ImageType.values().length];
            try {
                iArr[ImageType.VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ImageType.GIF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ImageType.ANIMATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public final void setImage(AnimatedImageCardItem animatedImageCardItem) {
        setImage$default(this, animatedImageCardItem, 0, 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HeroImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        this.defaultTextColorResId = R.color.hero_image_vw_default_text_color;
        this.defaultBackgroundColorResId = R.color.hero_image_vw_default_bg_color;
        this.defaultPlaceHolderIconResId = R.string.icon_all_activities;
        ConstraintLayout.inflate(context, R.layout.hero_image_view, (ViewGroup) this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeroImageView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeroImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final int getDefaultTextColorResId() {
        return this.defaultTextColorResId;
    }

    public final void setDefaultTextColorResId(int i) {
        ((TextView) _$_findCachedViewById(R.id.placeholder_icon)).setTextColor(i);
        this.defaultTextColorResId = i;
    }

    public final int getDefaultBackgroundColorResId() {
        return this.defaultBackgroundColorResId;
    }

    public final void setDefaultBackgroundColorResId(int i) {
        ((TextView) _$_findCachedViewById(R.id.placeholder_icon)).setBackgroundColor(i);
        this.defaultBackgroundColorResId = i;
    }

    public final int getDefaultPlaceHolderIconResId() {
        return this.defaultPlaceHolderIconResId;
    }

    public final void setDefaultPlaceHolderIconResId(int i) {
        ((TextView) _$_findCachedViewById(R.id.placeholder_icon)).setText(getContext().getString(i));
        this.defaultPlaceHolderIconResId = i;
    }

    public static /* synthetic */ void setImage$default(HeroImageView heroImageView, AnimatedImageCardItem animatedImageCardItem, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = -1;
        }
        heroImageView.setImage(animatedImageCardItem, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setImage(AnimatedImageCardItem animatedImageCardItem, int repeatingCount) {
        int defaultHeight;
        Unit unit;
        ImageDefinition imageDefinition;
        AnimatedImageView.AnimationType animationType;
        Integer height;
        ((TextView) _$_findCachedViewById(R.id.placeholder_icon)).setVisibility(0);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (animatedImageCardItem != null && (height = animatedImageCardItem.getHeight()) != null) {
            defaultHeight = ViewUtil.convertDpToPixel(height.intValue(), getContext());
        } else {
            defaultHeight = setDefaultHeight();
        }
        layoutParams.height = defaultHeight;
        if (animatedImageCardItem == null || (imageDefinition = animatedImageCardItem.getImageDefinition()) == null) {
            unit = null;
        } else {
            TextView textView = (TextView) _$_findCachedViewById(R.id.placeholder_icon);
            if (textView != null) {
                Intrinsics.checkNotNullExpressionValue(textView, "placeholder_icon");
                textView.setTextColor(ViewUtil.computeEffectiveColor(textView.getContext(), imageDefinition.getPlaceHolderPeptasiaColorHex(), this.defaultTextColorResId));
                textView.setBackgroundColor(ViewUtil.computeEffectiveColor(textView.getContext(), imageDefinition.getPlaceHolderPeptasiaBackgroundColorHex(), this.defaultBackgroundColorResId));
                textView.setText(imageDefinition.getPlaceHolderPeptasia());
            }
            String imageRef = imageDefinition.getImageRef();
            if (imageRef != null && !StringsKt.isBlank(imageRef)) {
                AnimatedImageView.Options repeatCount = new AnimatedImageView.Options().showViewAfterAnimation().setRepeatCount(repeatingCount);
                int i = WhenMappings.$EnumSwitchMapping$0[imageDefinition.getImageType().ordinal()];
                if (i == 1) {
                    animationType = AnimatedImageView.AnimationType.VIDEO;
                } else if (i == 2) {
                    animationType = AnimatedImageView.AnimationType.GIF;
                } else if (i == 3) {
                    animationType = AnimatedImageView.AnimationType.LOTTIE;
                } else {
                    animationType = AnimatedImageView.AnimationType.STATIC;
                }
                ((AnimatedImageView) _$_findCachedViewById(R.id.animated_image_imgvw)).setContentFromUrl(imageDefinition.getImageRef(), repeatCount, animationType);
                ((TextView) _$_findCachedViewById(R.id.placeholder_icon)).setVisibility(8);
                String accessibilityText = imageDefinition.getAccessibilityText();
                if (accessibilityText != null) {
                    AccessibilityUtil.setCompositeViewContentDescription((View) this, accessibilityText);
                }
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            setDefaults();
        }
    }

    public final LottieAnimationView lottieAnimationView() {
        LottieAnimationView lottieAnimationViewFindViewById = ((AnimatedImageView) _$_findCachedViewById(R.id.animated_image_imgvw)).findViewById(R.id.animated_view_lottie_view);
        Intrinsics.checkNotNullExpressionValue(lottieAnimationViewFindViewById, "animated_image_imgvw.animated_view_lottie_view");
        return lottieAnimationViewFindViewById;
    }

    public final TextView placeholderTextView() {
        TextView textView = (TextView) _$_findCachedViewById(R.id.placeholder_icon);
        Intrinsics.checkNotNullExpressionValue(textView, "placeholder_icon");
        return textView;
    }

    private final void setDefaults() {
        TextView textView = (TextView) _$_findCachedViewById(R.id.placeholder_icon);
        textView.setText(textView.getContext().getString(this.defaultPlaceHolderIconResId));
        textView.setTextColor(textView.getContext().getColor(this.defaultTextColorResId));
        textView.setBackgroundColor(textView.getContext().getColor(this.defaultBackgroundColorResId));
    }

    private final int setDefaultHeight() {
        return MathKt.roundToInt(ViewUtil.dpToPixels(ViewUtil.computeImageHeightInDPBasedOnScreenWidth(getContext(), 1.7777778f), getContext()));
    }
}
