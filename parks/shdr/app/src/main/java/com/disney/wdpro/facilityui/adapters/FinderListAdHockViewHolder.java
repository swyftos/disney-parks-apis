package com.disney.wdpro.facilityui.adapters;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.model.SearchFinderItem;
import com.disney.wdpro.facilityui.views.CustomizeCropImageView;
import com.disney.wdpro.support.widget.TextFlowLayout;
import com.h6ah4i.android.widget.advrecyclerview.utils.AbstractExpandableItemViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/facilityui/adapters/FinderListAdHockViewHolder;", "Lcom/h6ah4i/android/widget/advrecyclerview/utils/AbstractExpandableItemViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "searchFinderItem", "Lcom/disney/wdpro/facilityui/model/SearchFinderItem;", "getSearchFinderItem", "()Lcom/disney/wdpro/facilityui/model/SearchFinderItem;", "setSearchFinderItem", "(Lcom/disney/wdpro/facilityui/model/SearchFinderItem;)V", "adHockItemView", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getAdHockItemView", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "titleTv", "Landroid/widget/TextView;", "getTitleTv", "()Landroid/widget/TextView;", "descriptionTv", "getDescriptionTv", "tagFlowLayout", "Lcom/disney/wdpro/support/widget/TextFlowLayout;", "getTagFlowLayout", "()Lcom/disney/wdpro/support/widget/TextFlowLayout;", "rightIv", "Lcom/disney/wdpro/facilityui/views/CustomizeCropImageView;", "getRightIv", "()Lcom/disney/wdpro/facilityui/views/CustomizeCropImageView;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinderListAdHockViewHolder extends AbstractExpandableItemViewHolder {
    private final ConstraintLayout adHockItemView;
    private final TextView descriptionTv;
    private final CustomizeCropImageView rightIv;
    private SearchFinderItem searchFinderItem;
    private final TextFlowLayout tagFlowLayout;
    private final TextView titleTv;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderListAdHockViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.adHockItemView = (ConstraintLayout) itemView.findViewById(R.id.adHockCL);
        this.titleTv = (TextView) itemView.findViewById(R.id.titleTv);
        this.descriptionTv = (TextView) itemView.findViewById(R.id.descriptionTv);
        this.tagFlowLayout = (TextFlowLayout) itemView.findViewById(R.id.textFlowLayout);
        this.rightIv = (CustomizeCropImageView) itemView.findViewById(R.id.rightIv);
    }

    public final ConstraintLayout getAdHockItemView() {
        return this.adHockItemView;
    }

    public final TextView getDescriptionTv() {
        return this.descriptionTv;
    }

    public final CustomizeCropImageView getRightIv() {
        return this.rightIv;
    }

    public final SearchFinderItem getSearchFinderItem() {
        return this.searchFinderItem;
    }

    public final TextFlowLayout getTagFlowLayout() {
        return this.tagFlowLayout;
    }

    public final TextView getTitleTv() {
        return this.titleTv;
    }

    public final void setSearchFinderItem(SearchFinderItem searchFinderItem) {
        this.searchFinderItem = searchFinderItem;
    }
}
