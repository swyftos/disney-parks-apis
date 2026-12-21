package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$styleable;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HeroImageHeader.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\n2\b\b\u0001\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\n2\b\b\u0001\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/common/view/HeroImageHeader;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "", "init", "(Landroid/util/AttributeSet;I)V", "", "fileName", "setHeroAnimationFile", "(Ljava/lang/String;)V", "resourceId", "setHeroImageResource", "(I)V", "Lcom/airbnb/lottie/LottieAnimationView;", "headerAnimationLottie", "Lcom/airbnb/lottie/LottieAnimationView;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class HeroImageHeader extends ConstraintLayout {
    private LottieAnimationView headerAnimationLottie;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeroImageHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        init(attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void init(AttributeSet attrs, int defStyle) {
        LayoutInflater.from(getContext()).inflate(R$layout.layout_hero_image_header, (ViewGroup) this, true);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R$styleable.HeroImageHeader, defStyle, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.HeroImageHeader_hero_header_fileName);
        int i = typedArrayObtainStyledAttributes.getInt(R$styleable.HeroImageHeader_hero_header_src, 0);
        LottieAnimationView lottieAnimationViewFindViewById = findViewById(R$id.headerAnimationLottie);
        this.headerAnimationLottie = lottieAnimationViewFindViewById;
        if (lottieAnimationViewFindViewById == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerAnimationLottie");
            lottieAnimationViewFindViewById = null;
        }
        if (string != null && string.length() != 0) {
            lottieAnimationViewFindViewById.setAnimation(string);
        } else {
            lottieAnimationViewFindViewById.setImageResource(i);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public void setHeroAnimationFile(String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        LottieAnimationView lottieAnimationView = this.headerAnimationLottie;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerAnimationLottie");
            lottieAnimationView = null;
        }
        lottieAnimationView.setAnimation(fileName);
    }

    public void setHeroImageResource(int resourceId) {
        LottieAnimationView lottieAnimationView = this.headerAnimationLottie;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerAnimationLottie");
            lottieAnimationView = null;
        }
        lottieAnimationView.setImageResource(resourceId);
    }
}
