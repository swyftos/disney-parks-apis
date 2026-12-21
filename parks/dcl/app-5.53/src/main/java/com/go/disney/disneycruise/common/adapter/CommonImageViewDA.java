package com.go.disney.disneycruise.common.adapter;

import android.content.res.Resources;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$drawable;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.view.LayoutViewHolder;
import com.squareup.picasso.Picasso;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CommonImageViewDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001c\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0016¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CommonImageViewDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/CommonImageViewDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/CommonImageViewRM;", "<init>", "()V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class CommonImageViewDA implements DelegateAdapter<ViewHolder, CommonImageViewRM> {
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    public void onBindViewHolder(ViewHolder holder, CommonImageViewRM item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dcl_commons_release(item);
    }

    /* JADX INFO: compiled from: CommonImageViewDA.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0010¢\u0006\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CommonImageViewDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/view/LayoutViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/CommonImageViewRM;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/CommonImageViewDA;Landroid/view/ViewGroup;)V", "bind", "", "item", "bind$dcl_commons_release", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nCommonImageViewDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonImageViewDA.kt\ncom/go/disney/disneycruise/common/adapter/CommonImageViewDA$ViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n1#2:101\n*E\n"})
    public final class ViewHolder extends LayoutViewHolder<CommonImageViewRM> {
        final /* synthetic */ CommonImageViewDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(CommonImageViewDA commonImageViewDA, ViewGroup viewGroup) {
            super(viewGroup, R$layout.layout_common_image_view);
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = commonImageViewDA;
        }

        public void bind$dcl_commons_release(CommonImageViewRM item) {
            Intrinsics.checkNotNullParameter(item, "item");
            ImageView imageView = (ImageView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.commonImageView);
            ConstraintLayout constraintLayoutFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.commonImageViewLayout);
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            Resources resources = ((RecyclerView.ViewHolder) this).itemView.getContext().getResources();
            if (item.getBitmap() != null) {
                imageView.setImageBitmap(item.getBitmap());
            } else if (item.getDrawable() != null) {
                imageView.setImageDrawable(item.getDrawable());
            } else if (item.getDrawableRes() != null) {
                imageView.setImageResource(item.getDrawableRes().intValue());
                layoutParams.width = ((RecyclerView.ViewHolder) this).itemView.getLayoutParams().width;
            } else {
                String imageUrl = item.getImageUrl();
                if (imageUrl == null || StringsKt.isBlank(imageUrl)) {
                    imageView.setImageDrawable(ContextCompat.getDrawable(((RecyclerView.ViewHolder) this).itemView.getContext(), R$drawable.ship_placeholder_4_by_3));
                } else if (item.getImageUrl() != null) {
                    Picasso.get().load(item.getImageUrl()).placeholder(R$drawable.ship_placeholder_4_by_3).into(imageView);
                }
            }
            if (item.getBackgroundRes() != null) {
                constraintLayoutFindViewById.setBackgroundResource(item.getBackgroundRes().intValue());
            }
            ImageView.ScaleType scaleType = item.getScaleType();
            if (scaleType != null) {
                imageView.setScaleType(scaleType);
            }
            Integer width = item.getWidth();
            if (width != null) {
                int iIntValue = width.intValue();
                if (iIntValue >= 0) {
                    iIntValue = resources.getDimensionPixelSize(iIntValue);
                }
                layoutParams.width = iIntValue;
            }
            Integer height = item.getHeight();
            if (height != null) {
                int iIntValue2 = height.intValue();
                if (iIntValue2 >= 0) {
                    iIntValue2 = resources.getDimensionPixelSize(iIntValue2);
                }
                layoutParams.height = iIntValue2;
            }
            Integer marginTop = item.getMarginTop();
            if (marginTop != null) {
                marginLayoutParams.topMargin = resources.getDimensionPixelSize(marginTop.intValue());
            }
            Integer marginBottom = item.getMarginBottom();
            if (marginBottom != null) {
                marginLayoutParams.bottomMargin = resources.getDimensionPixelSize(marginBottom.intValue());
            }
            String aspectRatio = item.getAspectRatio();
            if (aspectRatio != null) {
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.clone(constraintLayoutFindViewById);
                constraintSet.setDimensionRatio(imageView.getId(), aspectRatio);
                constraintSet.applyTo(constraintLayoutFindViewById);
            }
            if (item.getElevation() != null) {
                ViewCompat.setElevation(imageView, item.getElevation().intValue());
                imageView.setLayoutParams(layoutParams);
            }
            String contentDescription = item.getContentDescription();
            if (contentDescription != null) {
                ((RecyclerView.ViewHolder) this).itemView.setContentDescription(contentDescription);
            }
        }
    }
}
