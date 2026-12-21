package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieOnCompositionLoadedListener;
import com.airbnb.lottie.LottieTask;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.disney.wdpro.dlog.DLog;
import com.go.disney.disneycruise.R$drawable;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.CommonImageViewRM;
import com.go.disney.disneycruise.common.adapter.CommonLottieViewRM;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.squareup.picasso.Picasso;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CommonLottieView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0011\u001a\u00020\u0012H\u0002J\u000e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0015J\u000e\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0007J\u0014\u0010\u001a\u001a\u00020\u00122\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u001cJ\u0010\u0010\u001d\u001a\u00020\u00122\b\b\u0001\u0010\u001e\u001a\u00020\u0007J\u000e\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u0015J\u0006\u0010!\u001a\u00020\u0012J\u0006\u0010\"\u001a\u00020\u0012J\u0006\u0010#\u001a\u00020\u0012J\u0006\u0010$\u001a\u00020\u0012J\u0010\u0010%\u001a\u00020\u00122\b\u0010&\u001a\u0004\u0018\u00010\u0015J\u000e\u0010'\u001a\u00020\u00122\u0006\u0010(\u001a\u00020)J\u000e\u0010'\u001a\u00020\u00122\u0006\u0010*\u001a\u00020+J\u000e\u0010'\u001a\u00020\u00122\u0006\u0010*\u001a\u00020,J\u0010\u0010-\u001a\u00020\u00122\b\b\u0001\u0010.\u001a\u00020\u0007J\u0016\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u00152\u0006\u0010/\u001a\u000200R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/go/disney/disneycruise/common/view/CommonLottieView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "commonLottie", "Lcom/airbnb/lottie/LottieAnimationView;", "whiteCloseButton", "Landroid/widget/TextView;", "commonImageView", "Landroid/widget/ImageView;", "preferenceCenterHeaderContainer", "setFailureListener", "", "setLottieFile", "path", "", "setContentDescription", "contentDescription", "showCloseButton", "visibility", "setOnCloseButtonListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lkotlin/Function0;", "setPlaceholderImage", "placeholder", "setLottieUrl", "url", "playAnimation", "resumeAnimation", "pauseAnimation", "cancelAnimation", "setImageUrl", "imageUrl", "render", "recyclerViewType", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "commonLottieViewRM", "Lcom/go/disney/disneycruise/common/adapter/CommonLottieViewRM;", "Lcom/go/disney/disneycruise/common/adapter/CommonImageViewRM;", "setBottomMargin", "bottomMargin", "saveInCache", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nCommonLottieView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonLottieView.kt\ncom/go/disney/disneycruise/common/view/CommonLottieView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,228:1\n1#2:229\n*E\n"})
public final class CommonLottieView extends ConstraintLayout {
    private ImageView commonImageView;
    private LottieAnimationView commonLottie;
    private ConstraintLayout preferenceCenterHeaderContainer;
    private TextView whiteCloseButton;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CommonLottieView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CommonLottieView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public CommonLottieView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R$layout.view_common_lottie_view, (ViewGroup) this, true);
        this.commonLottie = findViewById(R$id.commonLottie);
        this.whiteCloseButton = (TextView) findViewById(R$id.whiteCloseButton);
        this.commonImageView = (ImageView) findViewById(R$id.commonImageView);
        this.preferenceCenterHeaderContainer = findViewById(R$id.preferenceCenterHeaderContainer);
        setFailureListener();
    }

    private final void setFailureListener() {
        this.commonLottie.setFailureListener(new LottieListener() { // from class: com.go.disney.disneycruise.common.view.CommonLottieView$$ExternalSyntheticLambda0
            public final void onResult(Object obj) {
                CommonLottieView.setFailureListener$lambda$0((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setFailureListener$lambda$0(Throwable th) {
        DLog.d(th.getLocalizedMessage(), new Object[0]);
    }

    public final void setLottieFile(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.commonLottie.setAnimation(path);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setContentDescription(String contentDescription) {
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        this.commonLottie.setContentDescription(contentDescription);
        this.whiteCloseButton.setContentDescription(getContext().getString(R$string.accessibility_dismiss_button));
    }

    public final void showCloseButton(int visibility) {
        this.whiteCloseButton.setVisibility(visibility);
    }

    public final void setOnCloseButtonListener(final Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.whiteCloseButton.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.view.CommonLottieView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                listener.invoke();
            }
        });
    }

    public final void setPlaceholderImage(int placeholder) {
        this.commonLottie.setImageResource(placeholder);
        this.commonImageView.setImageResource(placeholder);
    }

    public final void setLottieUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (URLUtil.isValidUrl(url)) {
            this.commonLottie.setAnimationFromUrl(url);
        }
    }

    public final void playAnimation() {
        this.commonLottie.playAnimation();
    }

    public final void resumeAnimation() {
        this.commonLottie.resumeAnimation();
    }

    public final void pauseAnimation() {
        this.commonLottie.pauseAnimation();
    }

    public final void cancelAnimation() {
        this.commonLottie.cancelAnimation();
    }

    public final void setImageUrl(String imageUrl) {
        Picasso.get().load(imageUrl).fit().placeholder(R$drawable.ship_placeholder_4_by_3).into(this.commonImageView);
    }

    public final void render(RecyclerViewType recyclerViewType) {
        Intrinsics.checkNotNullParameter(recyclerViewType, "recyclerViewType");
        if (recyclerViewType instanceof CommonLottieViewRM) {
            render((CommonLottieViewRM) recyclerViewType);
        } else if (recyclerViewType instanceof CommonImageViewRM) {
            render((CommonImageViewRM) recyclerViewType);
        } else {
            DLog.d("It is not a RecyclerViewType to manage Media", new Object[0]);
        }
    }

    public final void render(CommonLottieViewRM commonLottieViewRM) {
        Intrinsics.checkNotNullParameter(commonLottieViewRM, "commonLottieViewRM");
        this.commonLottie.setVisibility(0);
        this.commonImageView.setVisibility(8);
        Integer numValueOf = Integer.valueOf(commonLottieViewRM.getPlaceholder());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            setPlaceholderImage(numValueOf.intValue());
        }
        String path = commonLottieViewRM.getPath();
        if (path != null) {
            setLottieFile(path);
        }
        String url = commonLottieViewRM.getUrl();
        if (url != null) {
            setLottieUrl(url);
        }
        String contentDescription = commonLottieViewRM.getContentDescription();
        if (contentDescription != null) {
            setContentDescription(contentDescription);
        }
        if (commonLottieViewRM.getWithCloseButton()) {
            showCloseButton(0);
        } else {
            showCloseButton(8);
        }
        Integer bottomMargin = commonLottieViewRM.getBottomMargin();
        if (bottomMargin != null) {
            setBottomMargin(bottomMargin.intValue());
        }
        playAnimation();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void render(CommonImageViewRM commonLottieViewRM) {
        Intrinsics.checkNotNullParameter(commonLottieViewRM, "commonLottieViewRM");
        this.commonLottie.setVisibility(8);
        this.commonImageView.setVisibility(0);
        showCloseButton(8);
        ViewGroup.LayoutParams layoutParams = this.commonImageView.getLayoutParams();
        Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
        ViewGroup.LayoutParams layoutParams2 = this.commonImageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
        Resources resources = getContext().getResources();
        if (commonLottieViewRM.getBitmap() != null) {
            this.commonImageView.setImageBitmap(commonLottieViewRM.getBitmap());
        } else if (commonLottieViewRM.getDrawable() != null) {
            this.commonImageView.setImageDrawable(commonLottieViewRM.getDrawable());
        } else if (commonLottieViewRM.getDrawableRes() != null) {
            this.commonImageView.setImageResource(commonLottieViewRM.getDrawableRes().intValue());
            layoutParams.width = layoutParams.width;
        } else {
            String imageUrl = commonLottieViewRM.getImageUrl();
            if (imageUrl == null || StringsKt.isBlank(imageUrl)) {
                this.commonImageView.setImageDrawable(ContextCompat.getDrawable(getContext(), R$drawable.ship_placeholder_4_by_3));
            } else {
                String imageUrl2 = commonLottieViewRM.getImageUrl();
                if (imageUrl2 != null && !StringsKt.isBlank(imageUrl2)) {
                    setImageUrl(commonLottieViewRM.getImageUrl());
                }
            }
        }
        if (commonLottieViewRM.getBackgroundRes() != null) {
            this.preferenceCenterHeaderContainer.setBackgroundResource(commonLottieViewRM.getBackgroundRes().intValue());
        }
        ImageView.ScaleType scaleType = commonLottieViewRM.getScaleType();
        if (scaleType != null) {
            this.commonImageView.setScaleType(scaleType);
        }
        Integer width = commonLottieViewRM.getWidth();
        if (width != null) {
            int iIntValue = width.intValue();
            if (iIntValue >= 0) {
                iIntValue = resources.getDimensionPixelSize(iIntValue);
            }
            layoutParams.width = iIntValue;
        }
        Integer height = commonLottieViewRM.getHeight();
        if (height != null) {
            int iIntValue2 = height.intValue();
            if (iIntValue2 >= 0) {
                iIntValue2 = resources.getDimensionPixelSize(iIntValue2);
            }
            layoutParams.height = iIntValue2;
        }
        Integer marginTop = commonLottieViewRM.getMarginTop();
        if (marginTop != null) {
            marginLayoutParams.topMargin = resources.getDimensionPixelSize(marginTop.intValue());
        }
        Integer marginBottom = commonLottieViewRM.getMarginBottom();
        if (marginBottom != null) {
            marginLayoutParams.bottomMargin = resources.getDimensionPixelSize(marginBottom.intValue());
        }
        String aspectRatio = commonLottieViewRM.getAspectRatio();
        if (aspectRatio != null) {
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(this.preferenceCenterHeaderContainer);
            constraintSet.setDimensionRatio(this.commonImageView.getId(), aspectRatio);
            constraintSet.applyTo(this.preferenceCenterHeaderContainer);
        }
        if (commonLottieViewRM.getElevation() != null) {
            ViewCompat.setElevation(this.commonImageView, commonLottieViewRM.getElevation().intValue());
            this.commonImageView.setLayoutParams(layoutParams);
        }
        String contentDescription = commonLottieViewRM.getContentDescription();
        if (contentDescription != null) {
            setContentDescription((CharSequence) contentDescription);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setBottomMargin(int bottomMargin) {
        ViewGroup.LayoutParams layoutParams = this.commonLottie.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = getResources().getDimensionPixelSize(bottomMargin);
        this.commonLottie.setLayoutParams(marginLayoutParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setLottieUrl(String url, boolean saveInCache) {
        LottieTask lottieTaskFromUrl;
        Intrinsics.checkNotNullParameter(url, "url");
        if (URLUtil.isValidUrl(url)) {
            if (saveInCache) {
                lottieTaskFromUrl = LottieCompositionFactory.fromUrl(getContext(), url);
            } else {
                lottieTaskFromUrl = LottieCompositionFactory.fromUrl(getContext(), url, (String) null);
            }
            if (lottieTaskFromUrl != null) {
                lottieTaskFromUrl.addListener(new LottieListener() { // from class: com.go.disney.disneycruise.common.view.CommonLottieView$$ExternalSyntheticLambda2
                    public final void onResult(Object obj) {
                        CommonLottieView.setLottieUrl$lambda$19(this.f$0, (LottieComposition) obj);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setLottieUrl$lambda$19(final CommonLottieView commonLottieView, LottieComposition lottieComposition) {
        commonLottieView.commonLottie.setComposition(lottieComposition);
        commonLottieView.commonLottie.addLottieOnCompositionLoadedListener(new LottieOnCompositionLoadedListener() { // from class: com.go.disney.disneycruise.common.view.CommonLottieView$$ExternalSyntheticLambda3
            public final void onCompositionLoaded(LottieComposition lottieComposition2) {
                CommonLottieView.setLottieUrl$lambda$19$lambda$18(this.f$0, lottieComposition2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setLottieUrl$lambda$19$lambda$18(CommonLottieView commonLottieView, LottieComposition lottieComposition) {
        commonLottieView.commonLottie.playAnimation();
    }
}
