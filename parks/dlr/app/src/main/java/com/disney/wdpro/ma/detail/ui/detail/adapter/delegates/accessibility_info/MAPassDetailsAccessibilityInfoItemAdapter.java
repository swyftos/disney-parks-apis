package com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.accessibility_info;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.detail.ui.R;
import com.disney.wdpro.ma.detail.ui.detail.models.MAAccessibilityInfoUIModel;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/accessibility_info/MAPassDetailsAccessibilityInfoItemAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/accessibility_info/MAPassDetailsAccessibilityInfoItemAdapter$MAPassDetailsAccessibilityInfoItemViewHolder;", "", "Lcom/disney/wdpro/ma/detail/ui/detail/models/MAAccessibilityInfoUIModel;", "accessibilityItems", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "imageLoader", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/support/images/MAImageLoader;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/accessibility_info/MAPassDetailsAccessibilityInfoItemAdapter$MAPassDetailsAccessibilityInfoItemViewHolder;", "holder", "position", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/accessibility_info/MAPassDetailsAccessibilityInfoItemAdapter$MAPassDetailsAccessibilityInfoItemViewHolder;I)V", "getItemCount", "()I", "Ljava/util/List;", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "MAPassDetailsAccessibilityInfoItemViewHolder", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MAPassDetailsAccessibilityInfoItemAdapter extends RecyclerView.h<MAPassDetailsAccessibilityInfoItemViewHolder> {

    @NotNull
    private final List<MAAccessibilityInfoUIModel> accessibilityItems;

    @NotNull
    private final MAImageLoader imageLoader;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/accessibility_info/MAPassDetailsAccessibilityInfoItemAdapter$MAPassDetailsAccessibilityInfoItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/ImageView;", "accessibilityIconView", "Landroid/widget/ImageView;", "getAccessibilityIconView", "()Landroid/widget/ImageView;", "Landroid/widget/TextView;", "accessibilityDescriptionView", "Landroid/widget/TextView;", "getAccessibilityDescriptionView", "()Landroid/widget/TextView;", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final class MAPassDetailsAccessibilityInfoItemViewHolder extends RecyclerView.g0 {

        @NotNull
        private final TextView accessibilityDescriptionView;

        @NotNull
        private final ImageView accessibilityIconView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MAPassDetailsAccessibilityInfoItemViewHolder(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.detailsAccessibilityIcon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.accessibilityIconView = (ImageView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.detailsAccessibilityMessage);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.accessibilityDescriptionView = (TextView) viewFindViewById2;
        }

        @NotNull
        public final TextView getAccessibilityDescriptionView() {
            return this.accessibilityDescriptionView;
        }

        @NotNull
        public final ImageView getAccessibilityIconView() {
            return this.accessibilityIconView;
        }
    }

    public MAPassDetailsAccessibilityInfoItemAdapter(@NotNull List<MAAccessibilityInfoUIModel> list, @NotNull MAImageLoader mAImageLoader) {
        Intrinsics.checkNotNullParameter(list, "accessibilityItems");
        Intrinsics.checkNotNullParameter(mAImageLoader, "imageLoader");
        this.accessibilityItems = list;
        this.imageLoader = mAImageLoader;
    }

    public int getItemCount() {
        return this.accessibilityItems.size();
    }

    public void onBindViewHolder(@NotNull MAPassDetailsAccessibilityInfoItemViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        MAAccessibilityInfoUIModel mAAccessibilityInfoUIModel = this.accessibilityItems.get(position);
        MAImageLoader.load$default(this.imageLoader, mAAccessibilityInfoUIModel.getPeptasiaIcon(), holder.getAccessibilityIconView(), (MAImageCropStrategy) null, 4, (Object) null);
        holder.getAccessibilityDescriptionView().setText(mAAccessibilityInfoUIModel.getDescription());
    }

    @NotNull
    public MAPassDetailsAccessibilityInfoItemViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MAPassDetailsAccessibilityInfoItemViewHolder(ViewExtensionsKt.inflate$default(parent, R.layout.pass_details_accessibility_info_item, false, 2, (Object) null));
    }
}
