package at;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import ft.DescriptionItem;
import javax.inject.Inject;
import ls.j2;
import ls.l2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class t implements com.disney.wdpro.commons.adapter.c<a, DescriptionItem> {

    public class a extends RecyclerView.f0 {
        TextView descriptionTextView;

        public a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.finderitem_row_description, viewGroup, false));
            this.descriptionTextView = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.finder_detail_description);
        }
    }

    @Inject
    public t() {
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, DescriptionItem descriptionItem) {
        String description = descriptionItem.getFinderItem().getDescription();
        if (description != null) {
            com.disney.wdpro.support.util.a.c(aVar.descriptionTextView, description);
        }
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup);
    }
}
