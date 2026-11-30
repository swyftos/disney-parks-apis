package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.l2;
import javax.inject.Inject;
import jo.DescriptionItem;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class t implements com.disney.wdpro.commons.adapter.c<a, DescriptionItem> {

    public class a extends RecyclerView.g0 {
        TextView descriptionTextView;

        public a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.finderitem_row_description, viewGroup, false));
            this.descriptionTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(j2.finder_detail_description);
        }
    }

    @Inject
    public t() {
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, DescriptionItem descriptionItem) {
        String description = descriptionItem.getFinderItem().getDescription();
        if (description != null) {
            com.disney.wdpro.support.util.z.c(aVar.descriptionTextView, description);
        }
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup);
    }
}
