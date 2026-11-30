package com.disney.wdpro.apcommerce.ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.ui.model.LinkWithIconAndDescriptionSectionItem;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.support.util.e0;
import com.google.common.base.y;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class LinkWithIconAndDescriptionDelegateAdapter implements com.disney.wdpro.commons.adapter.c<LinkWithIconAndDescriptionViewHolder, LinkWithIconAndDescriptionSectionItem> {
    private final OnLinkClickedListener onLinkClickedListener;

    public static class LinkWithIconAndDescriptionViewHolder extends RecyclerView.g0 {
        private final TextView icon;
        private final TextView linkDescription;
        private final TextView linkTitle;

        public LinkWithIconAndDescriptionViewHolder(ViewGroup viewGroup, int i) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
            this.icon = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_icon);
            this.linkTitle = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_link);
            this.linkDescription = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_description);
        }
    }

    public interface OnLinkClickedListener {
        void onLinkWithIconClicked(String str);
    }

    public LinkWithIconAndDescriptionDelegateAdapter(OnLinkClickedListener onLinkClickedListener) {
        this.onLinkClickedListener = onLinkClickedListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$0(String str, View view) {
        this.onLinkClickedListener.onLinkWithIconClicked(str);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public LinkWithIconAndDescriptionViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new LinkWithIconAndDescriptionViewHolder(viewGroup, R.layout.item_link_with_icon_and_description);
    }

    public void onBindViewHolder(LinkWithIconAndDescriptionViewHolder linkWithIconAndDescriptionViewHolder, LinkWithIconAndDescriptionSectionItem linkWithIconAndDescriptionSectionItem) {
        final String url;
        if (!y.b(linkWithIconAndDescriptionSectionItem.getLinkTitle())) {
            linkWithIconAndDescriptionViewHolder.linkTitle.setVisibility(0);
            linkWithIconAndDescriptionViewHolder.linkTitle.setText(linkWithIconAndDescriptionSectionItem.getLinkTitle());
            com.disney.wdpro.support.util.b.g(linkWithIconAndDescriptionViewHolder.linkTitle, linkWithIconAndDescriptionViewHolder.linkTitle.getText().toString());
            if (!y.b(linkWithIconAndDescriptionSectionItem.getUrl())) {
                if (APCommerceConstants.KEY_BLOCKOUT_CALENDAR_URL.equals(linkWithIconAndDescriptionSectionItem.getUrl()) || linkWithIconAndDescriptionSectionItem.getUrl().startsWith("http")) {
                    url = linkWithIconAndDescriptionSectionItem.getUrl();
                } else {
                    url = "https://" + linkWithIconAndDescriptionSectionItem.getWebBaseUrl() + linkWithIconAndDescriptionSectionItem.getUrl();
                }
                linkWithIconAndDescriptionViewHolder.linkTitle.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.apcommerce.ui.adapters.b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.a.lambda$onBindViewHolder$0(url, view);
                    }
                });
            }
            if (linkWithIconAndDescriptionSectionItem.getIconStringResource() != 0) {
                linkWithIconAndDescriptionViewHolder.icon.setVisibility(0);
                linkWithIconAndDescriptionViewHolder.icon.setText(((RecyclerView.g0) linkWithIconAndDescriptionViewHolder).itemView.getContext().getString(linkWithIconAndDescriptionSectionItem.getIconStringResource()));
            } else {
                linkWithIconAndDescriptionViewHolder.icon.setVisibility(8);
            }
        } else {
            linkWithIconAndDescriptionViewHolder.linkTitle.setVisibility(8);
            linkWithIconAndDescriptionViewHolder.icon.setVisibility(8);
        }
        if (!y.b(linkWithIconAndDescriptionSectionItem.getLinkDescription())) {
            linkWithIconAndDescriptionViewHolder.linkDescription.setVisibility(0);
            linkWithIconAndDescriptionViewHolder.linkDescription.setText(e0.j(linkWithIconAndDescriptionSectionItem.getLinkDescription()));
        } else {
            linkWithIconAndDescriptionViewHolder.linkDescription.setVisibility(8);
        }
    }
}
