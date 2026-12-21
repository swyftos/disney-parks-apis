package com.go.disney.disneycruise.widget;

import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.go.disney.disneycruise.R$drawable;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.common.model.sdui.Media;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GalleryAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001)B/\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0011\u001a\u00020\u0010*\u00020\f2\b\b\u0001\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001b\u001a\u00020\b2\n\u0010\u0019\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001a\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R&\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010!R(\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00100\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/go/disney/disneycruise/widget/GalleryAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/go/disney/disneycruise/widget/GalleryAdapter$GalleryViewHolder;", "", "Lcom/go/disney/disneycruise/common/model/sdui/Media;", "images", "Lkotlin/Function2;", "", "", "itemClickListener", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;)V", "Landroid/view/ViewGroup;", "", "layoutRes", "attachToRoot", "Landroid/view/View;", "inflate", "(Landroid/view/ViewGroup;IZ)Landroid/view/View;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/go/disney/disneycruise/widget/GalleryAdapter$GalleryViewHolder;", "getItemCount", "()I", "holder", "position", "onBindViewHolder", "(Lcom/go/disney/disneycruise/widget/GalleryAdapter$GalleryViewHolder;I)V", WebConstants.ALERT_DISPLAY, "setDisplayIndicator", "(Z)V", "Ljava/util/List;", "Lkotlin/jvm/functions/Function2;", "Landroid/util/SparseArray;", "views", "Landroid/util/SparseArray;", "getViews", "()Landroid/util/SparseArray;", "setViews", "(Landroid/util/SparseArray;)V", "GalleryViewHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class GalleryAdapter extends RecyclerView.Adapter<GalleryViewHolder> {
    private final List<Media> images;
    private final Function2<Boolean, Boolean, Unit> itemClickListener;
    private SparseArray<View> views;

    /* JADX WARN: Multi-variable type inference failed */
    public GalleryAdapter(List<Media> list, Function2<? super Boolean, ? super Boolean, Unit> function2) {
        Intrinsics.checkNotNullParameter(list, "images");
        Intrinsics.checkNotNullParameter(function2, "itemClickListener");
        this.images = list;
        this.itemClickListener = function2;
        this.views = new SparseArray<>();
    }

    public final SparseArray<View> getViews() {
        return this.views;
    }

    private final View inflate(ViewGroup viewGroup, int i, boolean z) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, z);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public GalleryViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new GalleryViewHolder(this, inflate(parent, R$layout.gallery_item_template, false));
    }

    public int getItemCount() {
        return this.images.size();
    }

    public void onBindViewHolder(GalleryViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(this.images.get(position));
    }

    public final void setDisplayIndicator(boolean display) {
        int size = this.views.size();
        for (int i = 0; i < size; i++) {
            ((TextView) this.views.get(i).findViewById(R$id.imageCaption)).setAlpha(display ? 1.0f : 0.0f);
        }
    }

    /* JADX INFO: compiled from: GalleryAdapter.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0018\u0010\n\u001a\n \b*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/widget/GalleryAdapter$GalleryViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "<init>", "(Lcom/go/disney/disneycruise/widget/GalleryAdapter;Landroid/view/View;)V", "imageCaption", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "Landroid/widget/TextView;", "imageView", "Lcom/go/disney/disneycruise/widget/TouchImageView;", "Lcom/go/disney/disneycruise/widget/TouchImageView;", "bind", "", OnBoardMetricsAnalyticsConstants.MEDIA, "Lcom/go/disney/disneycruise/common/model/sdui/Media;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class GalleryViewHolder extends RecyclerView.ViewHolder {
        private final TextView imageCaption;
        private final TouchImageView imageView;
        final /* synthetic */ GalleryAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GalleryViewHolder(GalleryAdapter galleryAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = galleryAdapter;
            this.imageCaption = (TextView) view.findViewById(R$id.imageCaption);
            this.imageView = (TouchImageView) view.findViewById(R$id.imageView);
        }

        public final void bind(Media media) {
            Intrinsics.checkNotNullParameter(media, OnBoardMetricsAnalyticsConstants.MEDIA);
            this.imageCaption.setText(media.getAccessibilityDescription());
            Glide.with(((RecyclerView.ViewHolder) this).itemView.getContext()).load(media.getMediaPath()).placeholder(R$drawable.ship_placeholder_4_by_3).centerCrop().fitCenter().listener(new RequestListener<Drawable>() { // from class: com.go.disney.disneycruise.widget.GalleryAdapter$GalleryViewHolder$bind$2$1
                public boolean onLoadFailed(GlideException p0, Object p1, Target<Drawable> p2, boolean p3) {
                    return false;
                }

                public /* bridge */ /* synthetic */ boolean onResourceReady(Object obj, Object obj2, Target target, DataSource dataSource, boolean z) {
                    return onResourceReady((Drawable) obj, obj2, (Target<Drawable>) target, dataSource, z);
                }

                public boolean onResourceReady(Drawable p0, Object p1, Target<Drawable> p2, DataSource p3, boolean p4) {
                    if (p0 == null) {
                        return false;
                    }
                    GalleryAdapter.GalleryViewHolder galleryViewHolder = this.this$0;
                    int intrinsicHeight = p0.getIntrinsicHeight();
                    ConstraintLayout.LayoutParams layoutParams = galleryViewHolder.imageCaption.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    ConstraintLayout.LayoutParams layoutParams2 = layoutParams;
                    layoutParams2.setMargins(((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin, ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + intrinsicHeight, ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin, ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin);
                    galleryViewHolder.imageCaption.setLayoutParams(layoutParams2);
                    return false;
                }
            }).into(this.imageView);
            AppCompatImageView appCompatImageView = this.imageView;
            final GalleryAdapter galleryAdapter = this.this$0;
            appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.widget.GalleryAdapter$GalleryViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GalleryAdapter.GalleryViewHolder.bind$lambda$2(this.f$0, galleryAdapter, view);
                }
            });
            View view = ((RecyclerView.ViewHolder) this).itemView;
            final GalleryAdapter galleryAdapter2 = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.widget.GalleryAdapter$GalleryViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    GalleryAdapter.GalleryViewHolder.bind$lambda$3(this.f$0, galleryAdapter2, view2);
                }
            });
            TouchImageView touchImageView = this.imageView;
            final GalleryAdapter galleryAdapter3 = this.this$0;
            touchImageView.setOnTouchImageViewListener(new TouchImageView.OnTouchImageViewListener() { // from class: com.go.disney.disneycruise.widget.GalleryAdapter$GalleryViewHolder$bind$5
                @Override // com.go.disney.disneycruise.widget.TouchImageView.OnTouchImageViewListener
                public void onMove() {
                    galleryAdapter3.itemClickListener.invoke(Boolean.FALSE, Boolean.valueOf(this.imageView.isZoomed()));
                }
            });
            this.this$0.getViews().put(getAdapterPosition(), ((RecyclerView.ViewHolder) this).itemView);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$2(GalleryViewHolder galleryViewHolder, GalleryAdapter galleryAdapter, View view) {
            if (galleryViewHolder.imageView.isZoomed()) {
                return;
            }
            galleryAdapter.itemClickListener.invoke(Boolean.TRUE, Boolean.FALSE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$3(GalleryViewHolder galleryViewHolder, GalleryAdapter galleryAdapter, View view) {
            if (galleryViewHolder.imageView.isZoomed()) {
                return;
            }
            galleryAdapter.itemClickListener.invoke(Boolean.TRUE, Boolean.FALSE);
        }
    }
}
