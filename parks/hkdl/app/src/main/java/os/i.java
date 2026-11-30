package os;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import javax.inject.Inject;
import ls.f2;
import ls.j2;
import ls.l2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class i implements com.disney.wdpro.commons.adapter.c<b, com.disney.wdpro.commons.adapter.g> {
    private final Context context;

    @Inject
    protected bp.l glueTextUtil;

    public static class a implements com.disney.wdpro.commons.adapter.g {
        private final int headerType;
        private final int statusResourceString;

        public a(int i, int i2) {
            this.headerType = i;
            this.statusResourceString = i2;
        }

        public int a() {
            return this.statusResourceString;
        }

        @Override // com.disney.wdpro.commons.adapter.g
        public int getViewType() {
            return this.headerType;
        }
    }

    public class b extends RecyclerView.f0 {
        private final TextView title;

        b(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.item_park_hours_header, viewGroup, false));
            this.title = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.park_hours_item_header);
        }
    }

    @Inject
    public i(Context context) {
        this.context = context;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, com.disney.wdpro.commons.adapter.g gVar) {
        String strC = this.glueTextUtil.c(this.context.getString(((a) gVar).a()));
        bVar.title.setText(strC);
        bVar.title.setTextColor(androidx.core.content.a.getColor(((RecyclerView.f0) bVar).itemView.getContext(), f2.snowball_alert_orange));
        v80.b.e(bVar.title, strC);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup) {
        return new b(viewGroup);
    }
}
