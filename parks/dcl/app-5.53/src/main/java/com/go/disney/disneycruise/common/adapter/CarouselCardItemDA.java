package com.go.disney.disneycruise.common.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$drawable;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateCarouselEventListener;
import com.go.disney.disneycruise.common.model.sdui.Media;
import com.go.disney.disneycruise.common.model.sdui.Template414;
import com.go.disney.disneycruise.common.view.LayoutViewHolder;
import com.go.disney.disneycruise.sdui.model.GenericSectionsMapperUtilsKt;
import com.google.android.material.imageview.ShapeableImageView;
import com.squareup.picasso.Picasso;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CarouselCardItemDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000fB\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\nH\u0016J\u001c\u0010\u000b\u001a\u00020\f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CarouselCardItemDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/CarouselCardItemDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/CarouselCardItemRM;", "delegateEventListener", "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateCarouselEventListener;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateCarouselEventListener;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class CarouselCardItemDA implements DelegateAdapter<ViewHolder, CarouselCardItemRM> {
    private final DelegateCarouselEventListener delegateEventListener;

    public CarouselCardItemDA(DelegateCarouselEventListener delegateCarouselEventListener) {
        this.delegateEventListener = delegateCarouselEventListener;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    public void onBindViewHolder(ViewHolder holder, CarouselCardItemRM item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dcl_commons_release(item);
    }

    /* JADX INFO: compiled from: CarouselCardItemDA.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0010¢\u0006\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CarouselCardItemDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/view/LayoutViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/CarouselCardItemRM;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/CarouselCardItemDA;Landroid/view/ViewGroup;)V", "bind", "", "item", "bind$dcl_commons_release", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends LayoutViewHolder<CarouselCardItemRM> {
        final /* synthetic */ CarouselCardItemDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(CarouselCardItemDA carouselCardItemDA, ViewGroup viewGroup) {
            super(viewGroup, R$layout.view_carousel_card);
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = carouselCardItemDA;
        }

        public void bind$dcl_commons_release(CarouselCardItemRM item) {
            Intrinsics.checkNotNullParameter(item, "item");
            ShapeableImageView shapeableImageViewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.itemImage);
            TextView textView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.itemText);
            Media media = item.getCarouselCard().getMedia();
            Picasso.get().load(media != null ? media.getMediaPath() : null).placeholder(R$drawable.placeholder_2_3_sm).into(shapeableImageViewFindViewById);
            String title = item.getCarouselCard().getTitle();
            if (title != null) {
                textView.setText(title);
                ((RecyclerView.ViewHolder) this).itemView.setTag(Integer.valueOf(item.getIndex()));
                View view = ((RecyclerView.ViewHolder) this).itemView;
                view.setContentDescription(view.getContext().getResources().getString(R$string.accessibility_carousel_item, title, Integer.valueOf(item.getIndex() + 1), Integer.valueOf(item.getLength())));
            }
            final Template414 action = item.getCarouselCard().getAction();
            final CarouselCardItemDA carouselCardItemDA = this.this$0;
            ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.adapter.CarouselCardItemDA$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    CarouselCardItemDA.ViewHolder.bind$lambda$3$lambda$2(carouselCardItemDA, action, view2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$3$lambda$2(CarouselCardItemDA carouselCardItemDA, Template414 template414, View view) {
            DelegateCarouselEventListener delegateCarouselEventListener = carouselCardItemDA.delegateEventListener;
            if (delegateCarouselEventListener != null) {
                delegateCarouselEventListener.onClickEvent(1201, GenericSectionsMapperUtilsKt.buildActionEvent(template414));
            }
        }
    }
}
