package os;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import javax.inject.Inject;
import ls.g2;
import ls.l2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class b implements com.disney.wdpro.commons.adapter.c<C0110b, com.disney.wdpro.commons.adapter.g> {
    private final Context context;

    public static class a implements com.disney.wdpro.commons.adapter.g {
        @Override // com.disney.wdpro.commons.adapter.g
        public int getViewType() {
            return 15508;
        }
    }

    /* JADX INFO: renamed from: os.b$b, reason: collision with other inner class name */
    public class C0110b extends RecyclerView.f0 {
        C0110b(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.item_park_hours_disclaimer, viewGroup, false));
            ((RecyclerView.f0) this).itemView.setPadding(b.this.context.getResources().getDimensionPixelSize(g2.park_hours_margin_left), ((RecyclerView.f0) this).itemView.getPaddingTop(), ((RecyclerView.f0) this).itemView.getPaddingRight(), ((RecyclerView.f0) this).itemView.getPaddingBottom());
        }
    }

    @Inject
    public b(Context context) {
        this.context = context;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C0110b c0110b, com.disney.wdpro.commons.adapter.g gVar) {
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public C0110b onCreateViewHolder(ViewGroup viewGroup) {
        return new C0110b(viewGroup);
    }
}
