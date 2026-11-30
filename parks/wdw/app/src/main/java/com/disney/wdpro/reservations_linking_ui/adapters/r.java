package com.disney.wdpro.reservations_linking_ui.adapters;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes26.dex */
public class r implements com.disney.wdpro.support.sticky_header.f<a, q> {

    public static class a extends com.disney.wdpro.reservations_linking_ui.view.anim.a {
        private final View bottomShadow;
        private View header;
        private final TextView sectionSize;
        private TextView subTitle;
        private LinearLayout subtitleContainer;
        private TextView title;
        private final View topLine;

        public a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(s60.g.party_member_section_header, viewGroup, false));
            this.header = ((RecyclerView.g0) this).itemView.findViewById(s60.e.party_member_section_header);
            this.title = (TextView) ((RecyclerView.g0) this).itemView.findViewById(s60.e.party_member_section_header_item);
            this.sectionSize = (TextView) ((RecyclerView.g0) this).itemView.findViewById(s60.e.party_member_section_header_item_size);
            this.topLine = ((RecyclerView.g0) this).itemView.findViewById(s60.e.party_member_section_header_item_top_line);
            this.bottomShadow = ((RecyclerView.g0) this).itemView.findViewById(s60.e.party_member_section_header_item_bottom_line);
            this.subtitleContainer = (LinearLayout) ((RecyclerView.g0) this).itemView.findViewById(s60.e.party_section_subtitle_container);
            this.subTitle = (TextView) ((RecyclerView.g0) this).itemView.findViewById(s60.e.party_section_subtitle);
        }
    }

    private int a(q qVar) {
        return qVar.p() - qVar.f().size();
    }

    private boolean b(q qVar) {
        return a(qVar) <= 0;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindStickyHeaderViewHolder(a aVar, q qVar) {
        onBindViewHolder(aVar, qVar);
        aVar.topLine.setVisibility(8);
        aVar.bottomShadow.setVisibility(0);
        aVar.setAnimate(false);
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, q qVar) {
        Resources resources = ((RecyclerView.g0) aVar).itemView.getResources();
        aVar.title.setText(com.disney.wdpro.commons.utils.m.a(resources.getString(qVar.r())));
        int size = qVar.f().size();
        if (qVar.u()) {
            aVar.sectionSize.setText(resources.getString(s60.h.party_list_header_size, String.valueOf(size)));
            aVar.sectionSize.setVisibility(0);
            com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(((RecyclerView.g0) aVar).itemView.getContext());
            dVar.i(qVar.n()).m(String.format(com.disney.wdpro.commons.utils.m.a(resources.getString(size == 1 ? s60.h.party_num_guest_label : s60.h.party_num_guests_label)), Integer.valueOf(size)));
            aVar.header.setContentDescription(dVar.toString());
        } else {
            aVar.sectionSize.setVisibility(8);
            com.disney.wdpro.support.accessibility.d dVar2 = new com.disney.wdpro.support.accessibility.d(((RecyclerView.g0) aVar).itemView.getContext());
            dVar2.i(qVar.n()).i(s60.h.accessibility_party_unselected_header).f(String.format(com.disney.wdpro.commons.utils.m.a(resources.getString(size == 1 ? s60.h.party_num_guest_label : s60.h.party_num_guests_label)), Integer.valueOf(size)));
            aVar.header.setContentDescription(dVar2.toString());
        }
        if (qVar.t()) {
            aVar.subtitleContainer.setVisibility(0);
            if (b(qVar)) {
                aVar.subTitle.setText(com.disney.wdpro.commons.utils.m.a(resources.getString(qVar.o())));
                aVar.subTitle.setContentDescription(com.disney.wdpro.commons.utils.m.a(resources.getString(qVar.o())));
            } else {
                aVar.subTitle.setText(String.format(com.disney.wdpro.commons.utils.m.a(resources.getString(qVar.s())), Integer.valueOf(a(qVar))));
            }
        } else {
            aVar.subtitleContainer.setVisibility(8);
        }
        aVar.topLine.setVisibility(0);
        aVar.bottomShadow.setVisibility(8);
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup);
    }
}
