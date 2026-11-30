package com.disney.wdpro.facilityui.adapters;

import android.view.View;
import android.widget.ImageView;
import com.disney.wdpro.facilityui.R;
import com.h6ah4i.android.widget.advrecyclerview.utils.AbstractExpandableItemViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/facilityui/adapters/FinderListNoResultViewHolder;", "Lcom/h6ah4i/android/widget/advrecyclerview/utils/AbstractExpandableItemViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "mayLikeIv", "Landroid/widget/ImageView;", "getMayLikeIv", "()Landroid/widget/ImageView;", "bottomBgView", "getBottomBgView", "()Landroid/view/View;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinderListNoResultViewHolder extends AbstractExpandableItemViewHolder {
    private final View bottomBgView;
    private final ImageView mayLikeIv;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderListNoResultViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.mayLikeIv = (ImageView) itemView.findViewById(R.id.mayLikeIv);
        this.bottomBgView = itemView.findViewById(R.id.bottomBgView);
    }

    public final View getBottomBgView() {
        return this.bottomBgView;
    }

    public final ImageView getMayLikeIv() {
        return this.mayLikeIv;
    }
}
