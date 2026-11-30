package at;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import ft.AddressItem;
import javax.inject.Inject;
import ls.j2;
import ls.l2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class f1 implements com.disney.wdpro.commons.adapter.c<a, AddressItem> {

    public class a extends RecyclerView.f0 {
        TextView value;

        public a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.finder_detail_module_address, viewGroup, false));
            this.value = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.finder_detail_address_text);
        }
    }

    @Inject
    public f1() {
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, AddressItem addressItem) {
        aVar.value.setText(addressItem.getFinderDetailViewModel().d());
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup);
    }
}
