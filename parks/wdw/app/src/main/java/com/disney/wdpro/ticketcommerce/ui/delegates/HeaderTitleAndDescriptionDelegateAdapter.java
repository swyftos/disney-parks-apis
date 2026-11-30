package com.disney.wdpro.ticketcommerce.ui.delegates;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleAndDescriptionItem;
import com.disney.wdpro.ticketcommerce.ui.util.TextUtils;
import com.google.common.base.y;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class HeaderTitleAndDescriptionDelegateAdapter implements com.disney.wdpro.commons.adapter.c<HeaderTitleAndDescriptionViewHolder, HeaderTitleAndDescriptionItem>, com.disney.wdpro.commons.adapter.a<HeaderTitleAndDescriptionViewHolder, HeaderTitleAndDescriptionItem> {
    protected int layoutId;

    public static class HeaderTitleAndDescriptionViewHolder extends RecyclerView.g0 {
        private TextView description;
        private LinearLayout layoutHeaderTitleAndDescription;
        private TextView title;

        public HeaderTitleAndDescriptionViewHolder(ViewGroup viewGroup, int i) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
            this.title = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_title);
            this.description = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_description);
            this.layoutHeaderTitleAndDescription = (LinearLayout) ((RecyclerView.g0) this).itemView.findViewById(R.id.layout_header_title_and_description);
        }

        public LinearLayout getLayoutHeaderTitleAndDescription() {
            return this.layoutHeaderTitleAndDescription;
        }
    }

    public HeaderTitleAndDescriptionDelegateAdapter(int i) {
        this.layoutId = i;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindViewHolderAccessibility(HeaderTitleAndDescriptionViewHolder headerTitleAndDescriptionViewHolder, HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem) {
        if (headerTitleAndDescriptionItem.isAnnounceAccessibility()) {
            com.disney.wdpro.support.util.b.u(((RecyclerView.g0) headerTitleAndDescriptionViewHolder).itemView.getContext()).B(headerTitleAndDescriptionViewHolder.title);
            headerTitleAndDescriptionItem.setAnnounceAccessibility(false);
        }
    }

    public HeaderTitleAndDescriptionViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new HeaderTitleAndDescriptionViewHolder(viewGroup, this.layoutId);
    }

    public void onBindViewHolder(HeaderTitleAndDescriptionViewHolder headerTitleAndDescriptionViewHolder, HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem) {
        boolean z = true;
        boolean z2 = (y.b(headerTitleAndDescriptionItem.getTitle()) && headerTitleAndDescriptionItem.getTitleRes() == -1) ? false : true;
        if (y.b(headerTitleAndDescriptionItem.getDescription()) && headerTitleAndDescriptionItem.getDescriptionRes() == -1) {
            z = false;
        }
        if (headerTitleAndDescriptionItem.getTitleRes() != -1) {
            headerTitleAndDescriptionViewHolder.title.setText(headerTitleAndDescriptionItem.getTitleRes());
        } else {
            headerTitleAndDescriptionViewHolder.title.setText(TextUtils.createSpannedFromHtml(headerTitleAndDescriptionItem.getTitle()));
        }
        if (headerTitleAndDescriptionItem.getDescriptionRes() != -1) {
            headerTitleAndDescriptionViewHolder.description.setText(headerTitleAndDescriptionItem.getDescriptionRes());
        } else if (headerTitleAndDescriptionItem.isSpannableString()) {
            headerTitleAndDescriptionViewHolder.description.setText(TextUtils.createSpannedFromHtml(headerTitleAndDescriptionItem.getDescription()));
        } else {
            headerTitleAndDescriptionViewHolder.description.setText(headerTitleAndDescriptionItem.getDescription());
        }
        headerTitleAndDescriptionViewHolder.title.setVisibility(z2 ? 0 : 8);
        headerTitleAndDescriptionViewHolder.description.setVisibility(z ? 0 : 8);
        if (headerTitleAndDescriptionItem.isAnnounceAccessibility()) {
            com.disney.wdpro.support.util.b.u(((RecyclerView.g0) headerTitleAndDescriptionViewHolder).itemView.getContext()).B(headerTitleAndDescriptionViewHolder.title);
            headerTitleAndDescriptionItem.setAnnounceAccessibility(false);
        }
    }
}
