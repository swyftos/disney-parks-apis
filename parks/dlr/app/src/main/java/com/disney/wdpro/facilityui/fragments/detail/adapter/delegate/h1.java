package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.l2;
import javax.inject.Inject;
import jo.AddressItem;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class h1 implements com.disney.wdpro.commons.adapter.c<a, AddressItem> {

    public class a extends RecyclerView.g0 {
        TextView value;

        public a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.finder_detail_module_address, viewGroup, false));
            this.value = (TextView) ((RecyclerView.g0) this).itemView.findViewById(j2.finder_detail_address_text);
        }
    }

    @Inject
    public h1() {
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, AddressItem addressItem) {
        aVar.value.setText(addressItem.getFinderDetailViewModel().d());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup);
    }
}
