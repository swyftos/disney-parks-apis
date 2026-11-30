package com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.choose_party;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.utils.m;

/* JADX INFO: loaded from: classes32.dex */
public class i implements ql.a<a, k> {
    private int headerTitleResourceWithQuantity;

    public class a extends com.disney.wdpro.android.mdx.views.anim.a {
        private final View bottomShadow;
        private View headerLayout;
        private final TextView sectionSize;
        private TextView subTitle;
        private LinearLayout subtitleContainer;
        private TextView title;
        private final View topLine;

        public a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(vk.i.mdx_party_member_section_header, viewGroup, false));
            this.title = (TextView) ((RecyclerView.g0) this).itemView.findViewById(vk.g.mdx_party_member_section_header_item);
            this.headerLayout = ((RecyclerView.g0) this).itemView.findViewById(vk.g.mdx_party_member_section_header_item_layout);
            this.sectionSize = (TextView) ((RecyclerView.g0) this).itemView.findViewById(vk.g.mdx_party_member_section_header_item_size);
            this.topLine = ((RecyclerView.g0) this).itemView.findViewById(vk.g.mdx_party_member_section_header_item_top_line);
            this.bottomShadow = ((RecyclerView.g0) this).itemView.findViewById(vk.g.mdx_party_member_section_header_item_bottom_line);
            this.subtitleContainer = (LinearLayout) ((RecyclerView.g0) this).itemView.findViewById(vk.g.mdx_party_section_subtitle_container);
            this.subTitle = (TextView) ((RecyclerView.g0) this).itemView.findViewById(vk.g.mdx_party_section_subtitle);
        }
    }

    private int a(k kVar) {
        return kVar.p() - kVar.f().size();
    }

    private boolean b(k kVar) {
        return a(kVar) <= 0;
    }

    @Override // ql.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindStickyHeaderViewHolder(a aVar, k kVar) {
        onBindViewHolder(aVar, kVar);
        aVar.topLine.setVisibility(8);
        aVar.bottomShadow.setVisibility(0);
        aVar.setAnimate(false);
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, k kVar) {
        Resources resources = ((RecyclerView.g0) aVar).itemView.getResources();
        int size = kVar.f().size();
        if (this.headerTitleResourceWithQuantity != 0) {
            aVar.title.setText(resources.getQuantityString(this.headerTitleResourceWithQuantity, size, Integer.valueOf(size)));
        } else {
            aVar.title.setText(m.a(resources.getString(kVar.r())));
        }
        if (kVar.u()) {
            aVar.sectionSize.setText(resources.getString(vk.k.mdx_party_list_header_size, Integer.valueOf(size)));
            aVar.sectionSize.setVisibility(0);
            aVar.headerLayout.setContentDescription(m.a(resources.getString(kVar.n())));
            com.disney.wdpro.support.util.b.e(aVar.headerLayout, vk.j.accessible_detail_party_size, size);
        } else {
            aVar.sectionSize.setVisibility(8);
            com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(((RecyclerView.g0) aVar).itemView.getContext());
            dVar.m(m.a(resources.getString(kVar.n()))).k(vk.k.mdx_accessibility_party_unselected_header).f(resources.getQuantityString(vk.j.accessible_detail_party_size, size, Integer.valueOf(size)));
            aVar.headerLayout.setContentDescription(dVar.toString());
        }
        if (kVar.t()) {
            aVar.subtitleContainer.setVisibility(0);
            if (b(kVar)) {
                aVar.subTitle.setText(kVar.o());
            } else {
                aVar.subTitle.setText(((RecyclerView.g0) aVar).itemView.getContext().getString(kVar.s(), Integer.valueOf(a(kVar))));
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
