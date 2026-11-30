package os;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import javax.inject.Inject;
import ls.g2;
import ls.j2;
import ls.l2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class q implements com.disney.wdpro.commons.adapter.c<a, cu.l> {
    private final Context context;

    public class a extends RecyclerView.f0 {
        private final TextView headerText;

        a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.today_item_header, viewGroup, false));
            ((RecyclerView.f0) this).itemView.setPadding(q.this.context.getResources().getDimensionPixelSize(g2.park_hours_margin_left), ((RecyclerView.f0) this).itemView.getPaddingTop(), ((RecyclerView.f0) this).itemView.getPaddingRight(), ((RecyclerView.f0) this).itemView.getPaddingBottom());
            this.headerText = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.park_hours_item_header);
        }
    }

    @Inject
    public q(Context context) {
        this.context = context;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, cu.l lVar) {
        aVar.headerText.setText(lVar.c());
        aVar.headerText.setTextColor(androidx.core.content.a.getColor(((RecyclerView.f0) aVar).itemView.getContext(), lVar.b()));
        ((RecyclerView.f0) aVar).itemView.setContentDescription(lVar.a(this.context));
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup);
    }
}
