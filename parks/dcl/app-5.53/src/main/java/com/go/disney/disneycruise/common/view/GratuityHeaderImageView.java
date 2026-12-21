package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.res.ResourcesCompat;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.RequestOptions;
import com.disney.wdpro.R;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.go.disney.disneycruise.R$dimen;
import com.go.disney.disneycruise.R$drawable;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$styleable;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.GratuityHeaderImage;
import com.go.disney.disneycruise.common.model.GratuityHeaderImageViewState;
import com.go.disney.disneycruise.util.AccessibilityUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GratuityHeaderImageView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/common/view/GratuityHeaderImageView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "", "readAttributes", "(Landroid/util/AttributeSet;I)V", "Lcom/go/disney/disneycruise/common/model/GratuityHeaderImageViewState;", "gratuityHeaderImageViewState", "render", "(Lcom/go/disney/disneycruise/common/model/GratuityHeaderImageViewState;)V", "Landroidx/cardview/widget/CardView;", "gratuityHeaderLayout", "Landroidx/cardview/widget/CardView;", "Landroidx/appcompat/widget/AppCompatImageView;", "gratuityHeaderImageView", "Landroidx/appcompat/widget/AppCompatImageView;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class GratuityHeaderImageView extends ConstraintLayout {
    private final AppCompatImageView gratuityHeaderImageView;
    private final CardView gratuityHeaderLayout;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GratuityHeaderImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        LayoutInflater.from(getContext()).inflate(R$layout.gratuity_image_view_header, (ViewGroup) this, true);
        this.gratuityHeaderLayout = findViewById(R$id.gratuityHeaderLayout);
        this.gratuityHeaderImageView = findViewById(R$id.gratuityHeaderImageView);
        readAttributes(attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void readAttributes(AttributeSet attrs, int defStyle) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R$styleable.GratuityHeaderImageView, defStyle, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.GratuityHeaderImageView_gratuityImageUrl);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.GratuityHeaderImageView_imageCornerRadius, R$dimen.gratuity_half_stack_header_image_corner_radius);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.GratuityHeaderImageView_startMargin, R.dimen.zero_dimen);
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.GratuityHeaderImageView_endMargin, R.dimen.zero_dimen);
        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.GratuityHeaderImageView_topMargin, R.dimen.zero_dimen);
        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.GratuityHeaderImageView_bottomMargin, R.dimen.zero_dimen);
        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.GratuityHeaderImageView_imageElevation, R$dimen.gratuity_half_stack_header_image_elevation);
        String string2 = typedArrayObtainStyledAttributes.getString(R$styleable.GratuityHeaderImageView_imageRatio);
        typedArrayObtainStyledAttributes.recycle();
        render(new GratuityHeaderImage(string, resourceId, resourceId2, resourceId3, resourceId4, resourceId5, resourceId6, string2, null, false, 768, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void render(GratuityHeaderImageViewState gratuityHeaderImageViewState) {
        Intrinsics.checkNotNullParameter(gratuityHeaderImageViewState, "gratuityHeaderImageViewState");
        if (gratuityHeaderImageViewState instanceof GratuityHeaderImage) {
            ViewGroup.LayoutParams layoutParams = this.gratuityHeaderLayout.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            GratuityHeaderImage gratuityHeaderImage = (GratuityHeaderImage) gratuityHeaderImageViewState;
            ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(getResources().getDimensionPixelSize(gratuityHeaderImage.getStartMargin()), getResources().getDimensionPixelSize(gratuityHeaderImage.getTopMargin()), getResources().getDimensionPixelSize(gratuityHeaderImage.getEndMargin()), getResources().getDimensionPixelSize(gratuityHeaderImage.getBottomMargin()));
            this.gratuityHeaderLayout.setRadius(ResourcesCompat.getFloat(getResources(), gratuityHeaderImage.getImageCornerRadius()));
            this.gratuityHeaderLayout.setElevation(ResourcesCompat.getFloat(getResources(), gratuityHeaderImage.getImageElevation()));
            RequestManager requestManagerWith = Glide.with(getContext());
            Object imageUrl = gratuityHeaderImage.getImageUrl();
            if (imageUrl == null) {
                imageUrl = Integer.valueOf(R$drawable.ship_placeholder_4_by_3);
            }
            requestManagerWith.load(imageUrl).apply(new RequestOptions().placeholder(R$drawable.ship_placeholder_4_by_3)).into(this.gratuityHeaderImageView);
            String imageRatio = gratuityHeaderImage.getImageRatio();
            if (imageRatio != null) {
                ConstraintLayout.LayoutParams layoutParams2 = this.gratuityHeaderLayout.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                layoutParams2.dimensionRatio = imageRatio;
            }
            this.gratuityHeaderImageView.setContentDescription(gratuityHeaderImage.getContentDescription());
            if (gratuityHeaderImage.getIsAccessibilityFocused() && AccessibilityUtil.getInstance(getContext()).isScreenReaderEnabled()) {
                AccessibilityUtils.setAccessibilityFocus$default(AccessibilityUtils.INSTANCE, this, 500L, false, 4, null);
            }
        }
    }
}
