package com.disney.wdpro.support.dashboard;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.support.R$color;
import com.disney.wdpro.support.R$id;
import com.disney.wdpro.support.R$layout;
import com.disney.wdpro.support.R$string;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.ViewUtil;
import com.disney.wdpro.support.views.AnimatedImageView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: HeroImageView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR*\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u000f\"\u0004\b\u001f\u0010 R*\u0010!\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u000f\"\u0004\b#\u0010 R*\u0010$\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001d\u001a\u0004\b%\u0010\u000f\"\u0004\b&\u0010 ¨\u0006'"}, d2 = {"Lcom/disney/wdpro/support/dashboard/HeroImageView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "setDefaults", "()V", "setDefaultHeight", "()I", "Lcom/disney/wdpro/support/dashboard/AnimatedImageCardItem;", "animatedImageCardItem", "repeatingCount", "setImage", "(Lcom/disney/wdpro/support/dashboard/AnimatedImageCardItem;I)V", "Landroid/widget/TextView;", "placeholderIcon", "Landroid/widget/TextView;", "Lcom/disney/wdpro/support/views/AnimatedImageView;", "animatedImageImgvw", "Lcom/disney/wdpro/support/views/AnimatedImageView;", "value", "defaultTextColorResId", "I", "getDefaultTextColorResId", "setDefaultTextColorResId", "(I)V", "defaultBackgroundColorResId", "getDefaultBackgroundColorResId", "setDefaultBackgroundColorResId", "defaultPlaceHolderIconResId", "getDefaultPlaceHolderIconResId", "setDefaultPlaceHolderIconResId", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class HeroImageView extends ConstraintLayout {
    private AnimatedImageView animatedImageImgvw;
    private int defaultBackgroundColorResId;
    private int defaultPlaceHolderIconResId;
    private int defaultTextColorResId;
    private TextView placeholderIcon;

    /* JADX INFO: compiled from: HeroImageView.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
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

    @JvmOverloads
    public final void setImage(AnimatedImageCardItem animatedImageCardItem) {
        setImage$default(this, animatedImageCardItem, 0, 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HeroImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.defaultTextColorResId = R$color.hero_image_vw_default_text_color;
        this.defaultBackgroundColorResId = R$color.hero_image_vw_default_bg_color;
        this.defaultPlaceHolderIconResId = R$string.icon_all_activities;
        View viewInflate = View.inflate(context, R$layout.hero_image_view, this);
        View viewFindViewById = viewInflate.findViewById(R$id.placeholder_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.placeholder_icon)");
        this.placeholderIcon = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.animated_image_imgvw);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "view.findViewById(R.id.animated_image_imgvw)");
        this.animatedImageImgvw = (AnimatedImageView) viewFindViewById2;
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
        this.placeholderIcon.setTextColor(i);
        this.defaultTextColorResId = i;
    }

    public final int getDefaultBackgroundColorResId() {
        return this.defaultBackgroundColorResId;
    }

    public final void setDefaultBackgroundColorResId(int i) {
        this.placeholderIcon.setBackgroundColor(i);
        this.defaultBackgroundColorResId = i;
    }

    public final int getDefaultPlaceHolderIconResId() {
        return this.defaultPlaceHolderIconResId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setDefaultPlaceHolderIconResId(int i) {
        this.placeholderIcon.setText(getContext().getString(i));
        this.defaultPlaceHolderIconResId = i;
    }

    public static /* synthetic */ void setImage$default(HeroImageView heroImageView, AnimatedImageCardItem animatedImageCardItem, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = -1;
        }
        heroImageView.setImage(animatedImageCardItem, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public final void setImage(AnimatedImageCardItem animatedImageCardItem, int repeatingCount) {
        int defaultHeight;
        ImageDefinition imageDefinition;
        AnimatedImageView.AnimationType animationType;
        Integer height;
        this.placeholderIcon.setVisibility(0);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (animatedImageCardItem != null && (height = animatedImageCardItem.getHeight()) != null) {
            defaultHeight = ViewUtil.convertDpToPixel(height.intValue(), getContext());
        } else {
            defaultHeight = setDefaultHeight();
        }
        layoutParams.height = defaultHeight;
        Unit unit = null;
        if (animatedImageCardItem != null && (imageDefinition = animatedImageCardItem.getImageDefinition()) != null) {
            TextView textView = this.placeholderIcon;
            if (textView != null) {
                textView.setTextColor(ViewUtil.computeEffectiveColor(textView.getContext(), imageDefinition.getPlaceHolderPeptasiaColorHex(), this.defaultTextColorResId));
                textView.setBackgroundColor(ViewUtil.computeEffectiveColor(textView.getContext(), imageDefinition.getPlaceHolderPeptasiaBackgroundColorHex(), this.defaultBackgroundColorResId));
                textView.setText(imageDefinition.getPlaceHolderPeptasia());
            }
            String imageRef = imageDefinition.getImageRef();
            if (imageRef != null && !StringsKt.isBlank(imageRef)) {
                this.animatedImageImgvw.setVisibility(0);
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
                this.animatedImageImgvw.setContentFromUrl(imageDefinition.getImageRef(), repeatCount, animationType);
                this.placeholderIcon.setVisibility(8);
                String accessibilityText = imageDefinition.getAccessibilityText();
                if (accessibilityText != null) {
                    AccessibilityUtil.setCompositeViewContentDescription(this, accessibilityText);
                    unit = Unit.INSTANCE;
                }
            } else {
                this.animatedImageImgvw.setVisibility(8);
                unit = Unit.INSTANCE;
            }
        }
        if (unit == null) {
            setDefaults();
        }
    }

    private final void setDefaults() {
        TextView textView = this.placeholderIcon;
        textView.setText(textView.getContext().getString(this.defaultPlaceHolderIconResId));
        textView.setTextColor(textView.getContext().getColor(this.defaultTextColorResId));
        textView.setBackgroundColor(textView.getContext().getColor(this.defaultBackgroundColorResId));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int setDefaultHeight() {
        return MathKt.roundToInt(ViewUtil.dpToPixels(ViewUtil.computeImageHeightInDPBasedOnScreenWidth(getContext(), 1.7777778f), getContext()));
    }
}
