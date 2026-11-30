package com.disney.wdpro.support.dashboard;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.facility.flex.e0;
import com.disney.wdpro.service.utils.Constants;
import com.disney.wdpro.support.views.AnimatedImageView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\nB\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\u000bJ\u001c\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020\u0007H\u0007J\u0006\u0010!\u001a\u00020\"J\u0006\u0010#\u001a\u00020\rJ\b\u0010$\u001a\u00020\u001dH\u0002J\b\u0010%\u001a\u00020\u0007H\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R&\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00078\u0006@FX\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R&\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00078\u0006@FX\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R&\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00078\u0006@FX\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015¨\u0006&"}, d2 = {"Lcom/disney/wdpro/support/dashboard/HeroImageView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "placeholderIcon", "Landroid/widget/TextView;", "animatedImageImgvw", "Lcom/disney/wdpro/support/views/AnimatedImageView;", Constants.VALUE, "defaultTextColorResId", "getDefaultTextColorResId", "()I", "setDefaultTextColorResId", "(I)V", "defaultBackgroundColorResId", "getDefaultBackgroundColorResId", "setDefaultBackgroundColorResId", "defaultPlaceHolderIconResId", "getDefaultPlaceHolderIconResId", "setDefaultPlaceHolderIconResId", "setImage", "", "animatedImageCardItem", "Lcom/disney/wdpro/support/dashboard/AnimatedImageCardItem;", "repeatingCount", "lottieAnimationView", "Lcom/airbnb/lottie/LottieAnimationView;", "placeholderTextView", "setDefaults", "setDefaultHeight", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HeroImageView extends ConstraintLayout {
    public static final int $stable = 8;

    @NotNull
    private AnimatedImageView animatedImageImgvw;
    private int defaultBackgroundColorResId;
    private int defaultPlaceHolderIconResId;
    private int defaultTextColorResId;

    @NotNull
    private TextView placeholderIcon;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HeroImageView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.defaultTextColorResId = h70.c.hero_image_vw_default_text_color;
        this.defaultBackgroundColorResId = h70.c.hero_image_vw_default_bg_color;
        this.defaultPlaceHolderIconResId = h70.l.icon_all_activities;
        View viewInflate = View.inflate(context, h70.i.hero_image_view, this);
        View viewFindViewById = viewInflate.findViewById(h70.g.placeholder_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.placeholderIcon = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(h70.g.animated_image_imgvw);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.animatedImageImgvw = (AnimatedImageView) viewFindViewById2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int setDefaultHeight() {
        return MathKt.roundToInt(e0.f(e0.c(getContext(), 1.7777778f), getContext()));
    }

    private final void setDefaults() {
        TextView textView = this.placeholderIcon;
        textView.setText(textView.getContext().getString(this.defaultPlaceHolderIconResId));
        textView.setTextColor(textView.getContext().getColor(this.defaultTextColorResId));
        textView.setBackgroundColor(textView.getContext().getColor(this.defaultBackgroundColorResId));
    }

    public static /* synthetic */ void setImage$default(HeroImageView heroImageView, AnimatedImageCardItem animatedImageCardItem, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = -1;
        }
        heroImageView.setImage(animatedImageCardItem, i);
    }

    public final int getDefaultBackgroundColorResId() {
        return this.defaultBackgroundColorResId;
    }

    public final int getDefaultPlaceHolderIconResId() {
        return this.defaultPlaceHolderIconResId;
    }

    public final int getDefaultTextColorResId() {
        return this.defaultTextColorResId;
    }

    @NotNull
    public final LottieAnimationView lottieAnimationView() {
        LottieAnimationView lottieAnimationView = this.animatedImageImgvw.getLottieAnimationView();
        Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "getLottieAnimationView(...)");
        return lottieAnimationView;
    }

    @NotNull
    /* JADX INFO: renamed from: placeholderTextView, reason: from getter */
    public final TextView getPlaceholderIcon() {
        return this.placeholderIcon;
    }

    public final void setDefaultBackgroundColorResId(int i) {
        this.placeholderIcon.setBackgroundColor(i);
        this.defaultBackgroundColorResId = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setDefaultPlaceHolderIconResId(int i) {
        this.placeholderIcon.setText(getContext().getString(i));
        this.defaultPlaceHolderIconResId = i;
    }

    public final void setDefaultTextColorResId(int i) {
        this.placeholderIcon.setTextColor(i);
        this.defaultTextColorResId = i;
    }

    @JvmOverloads
    public final void setImage(@Nullable AnimatedImageCardItem animatedImageCardItem) {
        setImage$default(this, animatedImageCardItem, 0, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public final void setImage(@Nullable AnimatedImageCardItem animatedImageCardItem, int repeatingCount) {
        ImageDefinition imageDefinition;
        Unit unit;
        AnimatedImageView.d dVar;
        Integer height;
        this.placeholderIcon.setVisibility(0);
        getLayoutParams().height = (animatedImageCardItem == null || (height = animatedImageCardItem.getHeight()) == null) ? setDefaultHeight() : e0.d(height.intValue(), getContext());
        if (animatedImageCardItem != null && (imageDefinition = animatedImageCardItem.getImageDefinition()) != null) {
            TextView textView = this.placeholderIcon;
            if (textView != null) {
                textView.setTextColor(e0.b(textView.getContext(), imageDefinition.getPlaceHolderPeptasiaColorHex(), this.defaultTextColorResId));
                textView.setBackgroundColor(e0.b(textView.getContext(), imageDefinition.getPlaceHolderPeptasiaBackgroundColorHex(), this.defaultBackgroundColorResId));
                textView.setText(imageDefinition.getPlaceHolderPeptasia());
            }
            String imageRef = imageDefinition.getImageRef();
            if (imageRef == null || StringsKt.isBlank(imageRef)) {
                this.animatedImageImgvw.setVisibility(8);
                unit = Unit.INSTANCE;
            } else {
                this.animatedImageImgvw.setVisibility(0);
                AnimatedImageView.f fVarJ = new AnimatedImageView.f().k().j(repeatingCount);
                int i = WhenMappings.$EnumSwitchMapping$0[imageDefinition.getImageType().ordinal()];
                if (i == 1) {
                    dVar = AnimatedImageView.d.VIDEO;
                } else if (i != 2) {
                    dVar = i != 3 ? AnimatedImageView.d.STATIC : AnimatedImageView.d.LOTTIE;
                } else {
                    dVar = AnimatedImageView.d.GIF;
                }
                this.animatedImageImgvw.y(imageDefinition.getImageRef(), fVarJ, dVar);
                this.placeholderIcon.setVisibility(8);
                String accessibilityText = imageDefinition.getAccessibilityText();
                if (accessibilityText != null) {
                    com.disney.wdpro.facility.flex.b.z(this, accessibilityText);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
            }
            if (unit != null) {
                return;
            }
        }
        setDefaults();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeroImageView(@NotNull Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeroImageView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
