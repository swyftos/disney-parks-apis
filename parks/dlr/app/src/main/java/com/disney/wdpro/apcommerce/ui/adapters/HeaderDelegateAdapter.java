package com.disney.wdpro.apcommerce.ui.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.widget.i;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.ui.model.TitleAndDescriptionTextItem;
import com.disney.wdpro.commons.adapter.g;
import com.google.common.base.y;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class HeaderDelegateAdapter implements com.disney.wdpro.commons.adapter.c<APLandingHeaderViewHolder, TitleAndDescriptionTextItem> {

    public static class APLandingHeaderViewHolder extends RecyclerView.g0 {
        public TextView description;
        public TextView title;

        public APLandingHeaderViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_text_and_description, viewGroup, false));
            this.title = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_title);
            this.description = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_description);
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public APLandingHeaderViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new APLandingHeaderViewHolder(viewGroup);
    }

    public void onBindViewHolder(APLandingHeaderViewHolder aPLandingHeaderViewHolder, TitleAndDescriptionTextItem titleAndDescriptionTextItem) {
        boolean z = true;
        boolean z2 = (y.b(titleAndDescriptionTextItem.getTitle()) && titleAndDescriptionTextItem.getTitleRes() == -1) ? false : true;
        if (y.b(titleAndDescriptionTextItem.getDescription()) && titleAndDescriptionTextItem.getDescriptionRes() == -1) {
            z = false;
        }
        if (titleAndDescriptionTextItem.getTitleRes() != -1) {
            aPLandingHeaderViewHolder.title.setText(titleAndDescriptionTextItem.getTitleRes());
        } else {
            aPLandingHeaderViewHolder.title.setText(titleAndDescriptionTextItem.getTitle());
        }
        if (titleAndDescriptionTextItem.getDescriptionRes() != -1) {
            aPLandingHeaderViewHolder.description.setText(titleAndDescriptionTextItem.getDescriptionRes());
        } else {
            aPLandingHeaderViewHolder.description.setText(titleAndDescriptionTextItem.getDescription());
        }
        aPLandingHeaderViewHolder.title.setVisibility(z2 ? 0 : 8);
        aPLandingHeaderViewHolder.description.setVisibility(z ? 0 : 8);
        i.n(aPLandingHeaderViewHolder.description, z2 ? R.style.TWDCFont_Light_B2_D : R.style.TWDCFont_Light_B2_G);
    }
}
