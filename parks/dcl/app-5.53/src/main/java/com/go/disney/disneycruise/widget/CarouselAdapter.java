package com.go.disney.disneycruise.widget;

import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.go.disney.disneycruise.R$drawable;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.android.gms.common.api.Api;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CarouselAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001bB%\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ \u0010\f\u001a\u00020\r*\u00020\u000e2\b\b\u0001\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0002J\u0018\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0010H\u0016J\b\u0010\u0016\u001a\u00020\u0010H\u0016J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0010H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/widget/CarouselAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/go/disney/disneycruise/widget/CarouselAdapter$CarouselHolder;", "carouselItems", "", "Lcom/go/disney/disneycruise/widget/CarouselPage;", "carouselPageProperties", "Lcom/go/disney/disneycruise/widget/CarouselPageProperties;", "carouselListener", "Lcom/go/disney/disneycruise/widget/CarouselListener;", "<init>", "(Ljava/util/List;Lcom/go/disney/disneycruise/widget/CarouselPageProperties;Lcom/go/disney/disneycruise/widget/CarouselListener;)V", "inflate", "Landroid/view/View;", "Landroid/view/ViewGroup;", "layoutRes", "", "attachToRoot", "", "onCreateViewHolder", "parent", "viewType", "getItemCount", "onBindViewHolder", "", "holder", "position", "CarouselHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class CarouselAdapter extends RecyclerView.Adapter<CarouselHolder> {
    private final List<CarouselPage> carouselItems;
    private final CarouselListener carouselListener;
    private final CarouselPageProperties carouselPageProperties;

    public int getItemCount() {
        return Api.BaseClientBuilder.API_PRIORITY_OTHER;
    }

    public CarouselAdapter(List<CarouselPage> list, CarouselPageProperties carouselPageProperties, CarouselListener carouselListener) {
        Intrinsics.checkNotNullParameter(list, "carouselItems");
        Intrinsics.checkNotNullParameter(carouselPageProperties, "carouselPageProperties");
        Intrinsics.checkNotNullParameter(carouselListener, "carouselListener");
        this.carouselItems = list;
        this.carouselPageProperties = carouselPageProperties;
        this.carouselListener = carouselListener;
    }

    private final View inflate(ViewGroup viewGroup, int i, boolean z) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, z);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public CarouselHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new CarouselHolder(inflate(parent, R$layout.view_image_carousel_item, false), this.carouselPageProperties, this.carouselListener);
    }

    public void onBindViewHolder(CarouselHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<CarouselPage> list = this.carouselItems;
        holder.bind(list.get(position % list.size()));
    }

    /* JADX INFO: compiled from: CarouselAdapter.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/widget/CarouselAdapter$CarouselHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View$OnClickListener;", "view", "Landroid/view/View;", "carouselPageProperties", "Lcom/go/disney/disneycruise/widget/CarouselPageProperties;", "carouselListener", "Lcom/go/disney/disneycruise/widget/CarouselListener;", "<init>", "(Landroid/view/View;Lcom/go/disney/disneycruise/widget/CarouselPageProperties;Lcom/go/disney/disneycruise/widget/CarouselListener;)V", "page", "Lcom/go/disney/disneycruise/widget/CarouselPage;", "carousel_title_text_view", "Landroid/widget/TextView;", "slider_item_image_view", "Landroid/widget/ImageView;", "carousel_info", "Landroid/widget/FrameLayout;", "bind", "", "onClick", "v", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class CarouselHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        private final CarouselListener carouselListener;
        private final CarouselPageProperties carouselPageProperties;
        private final FrameLayout carousel_info;
        private final TextView carousel_title_text_view;
        private CarouselPage page;
        private final ImageView slider_item_image_view;
        private View view;

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Intrinsics.checkNotNullParameter(v, "v");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CarouselHolder(View view, CarouselPageProperties carouselPageProperties, CarouselListener carouselListener) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(carouselPageProperties, "carouselPageProperties");
            Intrinsics.checkNotNullParameter(carouselListener, "carouselListener");
            this.view = view;
            this.carouselPageProperties = carouselPageProperties;
            this.carouselListener = carouselListener;
            View viewFindViewById = view.findViewById(R$id.carousel_title_text_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.carousel_title_text_view = (TextView) viewFindViewById;
            View viewFindViewById2 = this.view.findViewById(R$id.slider_item_image_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.slider_item_image_view = (ImageView) viewFindViewById2;
            View viewFindViewById3 = this.view.findViewById(R$id.carousel_info);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.carousel_info = (FrameLayout) viewFindViewById3;
            this.view.setOnClickListener(this);
            this.view.setOnTouchListener(new View.OnTouchListener() { // from class: com.go.disney.disneycruise.widget.CarouselAdapter$CarouselHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    return CarouselAdapter.CarouselHolder._init_$lambda$0(this.f$0, view2, motionEvent);
                }
            });
        }

        public final void bind(CarouselPage page) {
            Intrinsics.checkNotNullParameter(page, "page");
            this.page = page;
            RequestOptions requestOptionsPlaceholder = new RequestOptions().placeholder(this.carouselPageProperties.getPlaceholderResId());
            Intrinsics.checkNotNullExpressionValue(requestOptionsPlaceholder, "placeholder(...)");
            this.carousel_title_text_view.setText(page.getTitle());
            Glide.with(this.view.getContext()).setDefaultRequestOptions(requestOptionsPlaceholder).load(page.getUrl()).into(this.slider_item_image_view);
            this.carousel_title_text_view.setVisibility(this.carouselPageProperties.getShowTitle() ? 0 : 4);
            this.carousel_info.setBackground(this.carouselPageProperties.getShowShadow() ? ((RecyclerView.ViewHolder) this).itemView.getContext().getDrawable(R$drawable.bg_carousel_content) : null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean _init_$lambda$0(CarouselHolder carouselHolder, View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 0) {
                carouselHolder.carouselListener.onItemLongPress(carouselHolder.getAdapterPosition());
                return false;
            }
            if (action != 1) {
                return false;
            }
            carouselHolder.carouselListener.onItemTouchedUp(carouselHolder.getAdapterPosition());
            return false;
        }
    }
}
